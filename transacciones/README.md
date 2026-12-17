## Pruebas funcionales de la API

### 1. Ejecutar la aplicación

```bash
./gradlew bootRun
```

La aplicación esta disponible en `http://localhost:8080`.

### 2. Acceso a la base de datos H2

Ingresar a `http://localhost:8080/h2-console` con las siguientes credenciales:

| Parámetro | Valor                       |
|---|-----------------------------|
| Driver Class | org.h2.Driver               |
| JDBC URL | jdbc:h2:mem:transaccionesdb |
| User Name | user                        |
| Password | Vacío                       |

### 3. Carga de datos de prueba

Ejecutar las siguientes sentencias SQL sobre una base de datos recién inicializada:

```sql
INSERT INTO transaccion
(monto, estado, fecha_creacion, version)
VALUES
(100000, 'APROBADA', CURRENT_TIMESTAMP, 0),
(200000, 'PENDIENTE', CURRENT_TIMESTAMP, 0),
(300000, 'APROBADA', DATEADD('HOUR', -25, CURRENT_TIMESTAMP), 0),
(400000, 'REVERSADA', CURRENT_TIMESTAMP, 0),
(500000, 'RECHAZADA', CURRENT_TIMESTAMP, 0),
(600000, 'CREADA', CURRENT_TIMESTAMP, 0);
```

Consultar los registros insertados:

```sql
SELECT * FROM transaccion ORDER BY id;
```

### 4. Endpoint de reversión

```http
PATCH /transacciones/{id}/reversar
```

El endpoint no requiere cuerpo de solicitud.

#### Curl de Postman


```bash
curl -i -X PATCH \
  http://localhost:8080/transacciones/1/reversar
```
