# Sistema de Gestión de Usuarios

Aplicación de escritorio en **Java** con interfaz gráfica **Swing** y base de datos **MySQL**.

---

## Funcionalidades

- Acceso con usuario y contraseña
- Crear nueva cuenta
- Listar personas registradas
- Editar datos de una persona
- Eliminar un registro
- Cerrar sesión

---

## Tecnologías

- Java
- Swing
- MySQL
- JDBC
- MySQL Connector/J 9.6.0
- NetBeans

---

## Arquitectura MVC

| Capa        | Clases                                                                 |
|-------------|------------------------------------------------------------------------|
| Modelo      | `Persona`, `PersonaDAO`                                                |
| Vista       | `VentanaAcceso`, `VentanaRegistro`, `VentanaPrincipal`, `VentanaEditar`|
| Controlador | `ControladorAcceso`, `ControladorRegistro`, `ControladorPrincipal`, `ControladorEditar` |
| Conexión    | `ConexionBD`                                                           |
| Inicio      | `Main`                                                                 |

---

## Estructura del proyecto

```
src
├── conexion
│   └── ConexionBD.java
├── controlador
│   ├── ControladorAcceso.java
│   ├── ControladorRegistro.java
│   ├── ControladorPrincipal.java
│   └── ControladorEditar.java
├── modelo
│   ├── Persona.java
│   └── PersonaDAO.java
├── principal
│   └── Main.java
└── vista
    ├── VentanaAcceso.java
    ├── VentanaRegistro.java
    ├── VentanaPrincipal.java
    └── VentanaEditar.java
```

---

## Base de datos

- Nombre: `gestion_usuarios`
- Tabla principal: `personas`
- Campos: `id`, `nombre_usuario`, `nombre`, `apellido`, `telefono`, `correo`, `clave`

---

## Cómo ejecutar

1. Ejecutar el archivo `database.sql` en MySQL
2. Abrir el proyecto en NetBeans
3. Editar `ConexionBD.java` con su usuario y contraseña de MySQL
4. Confirmar que `mysql-connector-j-9.6.0.jar` está en las librerías del proyecto
5. Ejecutar la clase `principal.Main`

---

## Autor

Roy Ramirez
