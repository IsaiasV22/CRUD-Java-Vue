# Oracle XE en Docker

## Primera vez

```powershell
docker run -d --name oracle-db -p 1521:1521 -e ORACLE_PWD="<TU_PASSWORD>" -v volumen-bd:/opt/oracle/oradata container-registry.oracle.com/database/express:21.3.0-xe
docker logs -f oracle-db
```

- La base está lista cuando el log dice `DATABASE IS READY TO USE!`.
- `ORACLE_PWD` es la contraseña de `SYSTEM`.
- El volumen `volumen-bd` conserva los datos aunque se borre el contenedor.

## Siguientes veces

```powershell
docker start oracle-db
docker ps                       # debe aparecer oracle-db
```

Siguiente: [usuario de la app](03-usuario-app.md).
