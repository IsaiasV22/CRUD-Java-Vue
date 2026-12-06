-- Esquema de la plantilla (Oracle). Lo ejecuta el DBA, en orden: 01-esquema.sql y luego 02-datos.sql.
-- Las restricciones llevan nombre explícito: GlobalExceptionHandler las usa para responder 409.

create table departamento (
    id     number generated always as identity,
    nombre varchar2(100) not null,
    constraint pk_departamento primary key (id)
);

create table empleado (
    id               number generated always as identity,
    cedula           varchar2(20)  not null,
    nombre           varchar2(100) not null,
    correo           varchar2(100),
    tipo             varchar2(10)  not null,
    salario_base     number(12, 2),
    horas_trabajadas number(6, 2),
    tarifa_por_hora  number(10, 2),
    departamento_id  number        not null,
    constraint pk_empleado primary key (id),
    constraint uk_empleado_cedula unique (cedula),
    constraint ck_empleado_tipo check (tipo in ('PLANILLA', 'HORAS')),
    -- Cada tipo exige sus campos y deja vacíos los del otro (el código Java asume que no son nulos).
    constraint ck_empleado_campos check (
        (tipo = 'PLANILLA' and salario_base is not null
            and horas_trabajadas is null and tarifa_por_hora is null)
        or
        (tipo = 'HORAS' and salario_base is null
            and horas_trabajadas is not null and tarifa_por_hora is not null)
    ),
    constraint fk_empleado_departamento foreign key (departamento_id) references departamento (id)
);
