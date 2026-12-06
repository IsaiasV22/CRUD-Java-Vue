# Backend: herencia

Hay dos tipos de empleado con datos distintos:

| Tipo        | Clase               | Campos propios                       | Salario                          |
| ----------- | ------------------- | ------------------------------------ | -------------------------------- |
| `PLANILLA`  | `EmpleadoPlanilla`  | `salarioBase`                        | `salarioBase`                    |
| `HORAS`     | `EmpleadoPorHoras`  | `horasTrabajadas`, `tarifaPorHora`   | `horasTrabajadas * tarifaPorHora` |

Los datos comunes (cédula, nombre, correo, departamento) están en una clase abstracta.

## Una sola tabla: `SINGLE_TABLE`

JPA ofrece varias estrategias. Esta plantilla usa **una sola tabla** para todos los tipos: es la más simple y no necesita `JOIN`. El costo es que las columnas de un tipo quedan vacías en las filas del otro.

`entities/empleado/Empleado.java`:

```java
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
public abstract class Empleado {
    // id, cedula, nombre, correo, departamento ...

    public abstract String getTipo();
    public abstract double calcularSalario();
}
```

Cada subclase indica su valor del discriminador:

```java
@Entity
@DiscriminatorValue("PLANILLA")
public class EmpleadoPlanilla extends Empleado {
    @Positive
    private double salarioBase;

    @Override public String getTipo() { return "PLANILLA"; }
    @Override public double calcularSalario() { return salarioBase; }
}
```

- La columna `tipo` la escribe y lee JPA: **no es un campo de la clase**. `getTipo()` abstracto devuelve el mismo valor para usarlo en Java.
- Al leer, JPA mira `tipo` y crea el objeto de la clase correcta. `empleadoRepository.findAll()` devuelve `EmpleadoPlanilla` y `EmpleadoPorHoras` mezclados.
- `calcularSalario()` es **polimórfico**: cada tipo lo calcula a su manera, y quien lo llama no necesita saber el tipo.
- Los campos son `double` primitivo porque la restricción `ck_empleado_campos` garantiza que los del tipo nunca son nulos en la base.

## Un solo DTO

Una API con dos formas de empleado complicaría el frontend, así que hay **un `EmpleadoDTO` plano** con los tres campos opcionales (`salarioBase`, `horasTrabajadas`, `tarifaPorHora`) y el campo `tipo`.

### Entidad → DTO (`from`)

```java
dto.setSalario(e.calcularSalario());
switch (e) {
    case EmpleadoPlanilla p -> dto.setSalarioBase(p.getSalarioBase());
    case EmpleadoPorHoras h -> {
        dto.setHorasTrabajadas(h.getHorasTrabajadas());
        dto.setTarifaPorHora(h.getTarifaPorHora());
    }
    default -> { }
}
```

El `switch` con patrón de tipos (Java 21) llena solo los campos del tipo real.

### DTO → entidad (`toEntity`)

```java
Empleado e = switch (this.tipo) {
    case "PLANILLA" -> { var p = new EmpleadoPlanilla(); p.setSalarioBase(this.salarioBase); yield p; }
    case "HORAS"    -> { var h = new EmpleadoPorHoras(); /* horas y tarifa */ yield h; }
    default -> throw new IllegalArgumentException("Tipo de empleado no válido: " + this.tipo);
};
```

## Validación según el tipo

Las anotaciones del DTO no pueden saber que `salarioBase` es obligatorio *solo* si el tipo es PLANILLA. Eso lo hace `EmpleadoDTO.validarPorTipo()`, que devuelve `{ campo: mensaje }`; el servicio lanza `ValidacionException` si hay errores y el handler responde 400 ([errores](08-errores.md)). La base lo vuelve a garantizar con `ck_empleado_campos`.

## El tipo no se puede cambiar

Una fila ya guardada no puede cambiar de subclase con JPA. En vez de forzarlo, `updateEmpleado` lo rechaza con 400:

```java
if (!actual.getTipo().equals(dto.getTipo())) {
    throw new ValidacionException(Map.of("tipo", "No se puede cambiar el tipo de un empleado existente"));
}
```

Para otro tipo se borra el empleado y se crea uno nuevo. Como nada más referencia a `empleado`, solo cambia el `id`. El formulario del frontend deshabilita el select de tipo al editar.

## Agregar un tercer tipo

1. Crear la subclase con su `@DiscriminatorValue`, sus campos y `getTipo`/`calcularSalario`.
2. Agregar la columna en `db/01-esquema.sql`, el valor en `ck_empleado_tipo` y su rama en `ck_empleado_campos`.
3. Agregar el campo al `EmpleadoDTO`, y una rama en `validarPorTipo`, `from` y `toEntity`.
4. Agregar el tipo a las opciones y los campos del formulario.

Siguiente: [servicio y controlador](07-servicio-controlador.md).
