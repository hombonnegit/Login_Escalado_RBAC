# Sistema de Inicio de Sesión Basico con Acceso por Rol (Java + Swing)

El siguiente proyecto de Java implementa un sistema de login basico, con control de acceso basado en roles. Está desarrollado utilizando programación orientada a objetos (POO) y una interfaz gráfica con Swing. Los usuarios pueden registrarse, iniciar sesión y acceder a funcionalidades según su rol. 

---
Caracteristicas Principales:

- Registro de usuarios con nombre, clave y rol
- Inicio de sesión con validación de credenciales
- Control de acceso según permisos del rol
- Interfaz gráfica amigable
- Persistencia de usuarios en archivo local (`usuarios.dat`)
- Botón de cierre de sesión para volver al menú principal

---

Roles disponibles y permisos

| Rol                     | Permisos                            |
|------------------------|-------------------------------------|
| Personal               | LECTURA                             |
| Jefe de Área           | LECTURA, EDICIÓN                    |
| Gerente                | LECTURA, EDICIÓN, APROBACIÓN        |
| Director               | LECTURA, EDICIÓN, APROBACIÓN, DECISIÓN |
| Supervisor             | LECTURA, CONTROL                    |
| Administrador del Sistema | GESTIÓN_TOTAL                    |

---

---

Principios SOLID aplicados

- S - Responsabilidad Única**: Cada clase tiene una función clara (modelo, vista, lógica).
- O - Abierto/Cerrado**: Se pueden agregar nuevos roles sin modificar el código existente.
- L - Sustitución de Liskov**: Subclases de `Usuario` pueden reemplazarlo sin romper el sistema.
- I - Segregación de Interfaces**: Las clases definen solo los métodos que necesitan.
- D - Inversión de Dependencias**: `SistemaLogin` depende de abstracciones (`Usuario`, `Rol`), no de implementaciones concretas.

---

Patrones de diseño utilizados

- **Singleton**: `SistemaLogin` garantiza una única instancia global.
- **Strategy (implícito)**: Cada `Rol` define su propia estrategia de permisos.
- **Factory (manual)**: Los roles se crean dinámicamente según el tipo seleccionado.
- **MVC (estructural)**: Separación entre modelo (`Usuario`, `Rol`), vista (`Frames`) y ejecutable principal (`main`).

---

Persistencia

Los usuarios registrados se guardan en el archivo `usuarios.dat` mediante serialización. Este archivo se carga automáticamente al iniciar la aplicación, permitiendo conservar los datos entre sesiones.

---

Instrucciones

1. Descargar el proyecto
2. Ejecutar la clase `Main.java` con su editor de preferencia
3. Registrar un nuevo usuario o iniciá sesión con uno existente
4. Acceder al panel según el rol
5. Usar el botón "Cerrar sesión" para volver al menú principal

---

Requisitos

- Java 8 o superior
- NetBeans IDE u otro editor de codigo

---

Licencia

Este proyecto es de uso académico y libre distribución. Podés modificarlo, extenderlo o adaptarlo según tus necesidades.

---

** Desarrollado como parte de ejercicio práctica en POO y diseño de software, por ende se encuentra en una version basica con el fin de implementar futuras funciones

