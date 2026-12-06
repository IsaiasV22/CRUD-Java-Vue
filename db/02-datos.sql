-- Datos de ejemplo. Ejecutar después de 01-esquema.sql.

insert into departamento (nombre) values ('Recursos Humanos');
insert into departamento (nombre) values ('Tecnología');
insert into departamento (nombre) values ('Ventas');

insert into empleado (cedula, nombre, correo, tipo, salario_base, horas_trabajadas, tarifa_por_hora, departamento_id)
values ('123456789', 'Juan Pérez', 'juan.perez@example.com', 'PLANILLA', 50000.00, NULL, NULL, 1);
insert into empleado (cedula, nombre, correo, tipo, salario_base, horas_trabajadas, tarifa_por_hora, departamento_id)
values ('987654321', 'María Gómez', 'maria.gomez@example.com', 'PLANILLA', 55000.00, NULL, NULL, 2);
insert into empleado (cedula, nombre, correo, tipo, salario_base, horas_trabajadas, tarifa_por_hora, departamento_id)
values ('456789123', 'Carlos López', 'carlos.lopez@example.com', 'HORAS', NULL, 40.00, 25.00, 3);
insert into empleado (cedula, nombre, correo, tipo, salario_base, horas_trabajadas, tarifa_por_hora, departamento_id)
values ('789123456', 'Ana Torres', 'ana.torres@example.com', 'HORAS', NULL, 35.00, 30.00, 3);

commit;
