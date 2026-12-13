# Sistema de gestión de alquiler de vehiculos

Aplicacion de escritorio para administrar clientes, vehiculos y alquileres, con validación de datos, reglas de negocio y persistencia en SQL server.
Proyecto académico para el curso de Programación I.

![Demostración](docs/demo.gif)

**Stack:** Java · Swing · JDBC · SQL Server · FlatLaf · LGoodDatePicker

## Capturas
**Clientes** 
![Clientes](docs/clientes.png)
**Vehículos**
![Vehículos](docs/vehiculos.png)
**Alquileres**
![Alquileres](docs/alquileres.png)

## Arquitectura
MVC simplificado

```
vistas  →  controladores  →  dao  →  base de datos (SQL Server)
              ↓
           modelos / util
```

| Paquete | Responsabilidad |
|---|---|
| **modelos** | Entidades y reglas del dominio. |
| **dao** | Acceso a datos con JDBC. |
| **controladores** | Casos de uso y validaciones entre la interfaz y los datos. |
| **vistas** | Interfaz gráfica Swing. |
| **util** | componentes compartidos. |
| **app** | Punto de entrada. Crea y conecta todas las piezas. |


## Diagramas de clases
 Diagramas de clases aqui: [Diagramas](docs/Diagramas/)

 ## Cómo ejecutarlo

### Requisitos

- JDK **[21]** o superior.
- SQL Server accesible en localhost:1433.
- Librerías: · mssql-jdbc , · flatlaf y flatlaf-intellij-themes, · LGoodDatePicker y · dotenv-java.

### Pasos

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/DanRodriguez-dev/Sistema-de-Alquiler-de-Vehiculos.git]
   ```
2. Crea la base de datos **AlquilerVehiculos** y ejecuta el script **database/esquema.sql**.
3. Configura la conexión a la base de datos con un archivo **.env** en la raíz del proyecto:
   1. Copia la plantilla **.env.example** y renómbrala a **.env**.
   2. Abre **.env** y completa tus datos:
      ```
      DB_URL=jdbc:sqlserver://localhost:1433;databaseName=AlquilerVehiculos;encrypt=true;trustServerCertificate=true;loginTimeout=30
      DB_USER=tu_usuario
      DB_PASSWORD=tu_contraseña
      ```
4. Abre el proyecto en tu IDE con las librerías en el classpath y ejecutalo.
