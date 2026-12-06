# Oracle instalado en Windows

Alternativa a [Docker](01-oracle-docker.md).

```powershell
Get-Service | Where-Object Name -like "Oracle*"
lsnrctl status
```

- Deben estar en `Running`: `OracleService<SID>` (ej. `OracleServiceXE`) y `OracleOraDB..TNSListener`.
- Si están detenidos: `Start-Service OracleServiceXE` (como administrador).
- `lsnrctl status` lista los _services_ en `Services Summary`. Anotar el nombre.

Siguiente: [usuario de la app](03-usuario-app.md).
