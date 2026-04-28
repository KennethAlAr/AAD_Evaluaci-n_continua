# Sistema de Gestión de Clínica Veterinaria

Una aplicación de consola desarrollada en Java puro (JDBC) para administrar de forma integral los flujos de trabajo de una clínica veterinaria. Implementa arquitectura MVC (Modelo-Vista-Controlador simplificado mediante Menús) y el patrón de diseño DAO para la persistencia de datos.

## Características Principales

El sistema está dividido en tres grandes módulos operativos:

1. **Gestión de Base de Datos (CRUD Completo):**
    * **Clientes y Teléfonos:** Alta, baja y modificación de datos de contacto.
    * **Mascotas:** Registro detallado (especie, nombre, chip) vinculado a sus dueños mediante integridad referencial.
    * **Veterinarios:** Gestión del personal médico y sus números de colegiado.

2. **Gestión de Citas Médicas:**
    * Programación de nuevas visitas asociando un paciente (mascota) y un doctor (veterinario).
    * Modificación ágil de fechas, motivos y veterinarios asignados.
    * Sistema seguro de cancelación.

3. **Consultas e Inteligencia de Negocio (Historiales y Estadísticas):**
    * **Historiales Dinámicos:** Búsqueda de citas cruzando múltiples tablas para filtrar por Mascota, Cliente, Veterinario o Fecha exacta.
    * **Dashboard de Estadísticas:** Generación de rankings (Top 10) calculados mediante sentencias SQL complejas (`JOIN`, `GROUP BY`) para evaluar:
        * Veterinarios con mayor volumen de trabajo.
        * Mascotas y dueños más frecuentes (fidelización).
        * Volumen de visitas segmentado por especie.

## Tecnologías y Arquitectura

* **Lenguaje:** Java (SE).
* **Base de Datos:** PostgreSQL.
* **Patrones de Diseño:**
    * **DAO (Data Access Object):** Aislamiento de la lógica de acceso a datos (`ClienteDAO`, `MascotaDAO`, etc.).
    * **Modelos:** Representación de entidades del negocio.
* **Manejo de Fechas:** Implementación de `java.time.LocalDate` sincronizada con tipos `DATE` de SQL.

## Instalación y Configuración

### 1. Requisitos Previos
* Tener instalado el **JDK** (Java Development Kit).
* Tener instalado y en ejecución **PostgreSQL**.
* Incluir el **Driver JDBC de PostgreSQL** en las dependencias de tu proyecto.

### 2. Configuración de la Base de Datos
El sistema requiere una base de datos llamada `veterinario` con una estructura relacional específica (tablas vinculadas, claves foráneas, restricciones `ON DELETE CASCADE`, etc.).

Para configurar la base de datos automáticamente:
1. Crea una base de datos vacía llamada `veterinario` en tu servidor PostgreSQL.
2. Ejecuta el *script* SQL adjunto en este repositorio (`Creacion tablas.sql`).
3. Ejecuta el *script* de creación adjunto en este repositorio para llenar la BBDD con datos de prueba (`Insercion datos.sql`).

Asegúrate de configurar las credenciales en la clase `DatabaseConnection.java`:
```java
private static final String URL = "jdbc:postgresql://localhost:5432/veterinario";
private static final String USER = "postgres"; // Tu usuario local
private static final String PASSWORD = "tu_contraseña"; // Tu contraseña local