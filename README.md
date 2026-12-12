# 📧 AutoMail

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![SMTP](https://img.shields.io/badge/SMTP-Gmail-blue)
![Status](https://img.shields.io/badge/Estado-En%20desarrollo-yellow)

## 📖 Descripción

AutoMail es una aplicación desarrollada en Java que permite
enviar y programar correos electrónicos automáticamente mediante
el protocolo SMTP y el servicio de Gmail.

El proyecto aplica los principios de la Programación Orientada
a Objetos (POO), la separación de responsabilidades y la
programación concurrente.

Su objetivo es automatizar el envío de correos electrónicos
y facilitar la gestión de destinatarios y mensajes.

## 🚀 Funcionalidades

- [x] Envío de correos electrónicos mediante SMTP.
- [x] Gestión de destinatarios.
- [x] Personalización del asunto y mensaje.
- [x] Programación de correos por fecha y hora.
- [x] Ejecución automática de envíos.
- [x] Gestión de estados de los correos.
- [x] Soporte para archivos adjuntos.
- [x] Manejo de credenciales mediante variables de entorno.
- [ ] Menú interactivo por consola.
- [ ] Historial de envíos.
- [ ] Persistencia de datos con SQLite.
- [ ] Interfaz gráfica.

## 🛠️ Tecnologías utilizadas

- Java
- Maven
- Jakarta Mail
- SMTP
- ScheduledExecutorService
- IntelliJ IDEA
- Git y GitHub

## 📂 Estructura del proyecto

```text
AutoMail/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/automail/
│       │       ├── models/
│       │       │   ├── Destinatario.java
│       │       │   ├── Correo.java
│       │       │   └── CorreoProgramado.java
│       │       ├── services/
│       │       │   ├── GestorCorreos.java
│       │       │   ├── ServicioEmail.java
│       │       │   └── ProgramadorCorreo.java
│       │       └── Main.java
│       └── resources/
├── pom.xml
├── .gitignore
└── README.md
```

## 🧠 Conceptos aplicados

Durante el desarrollo del proyecto se aplicaron los siguientes
conceptos de programación:

- Programación Orientada a Objetos.
- Encapsulamiento y abstracción.
- Composición de objetos.
- Inyección de dependencias.
- Colecciones y estructuras de datos.
- Manejo de excepciones.
- Programación concurrente.
- Referencias a métodos.
- Automatización de tareas.

## ⚙️ Configuración y ejecución

### Requisitos

- JDK 21 o superior.
- Maven.
- Una cuenta de Gmail.
- Contraseña de aplicación de Google.

### Configuración de credenciales

Configurar las siguientes variables de entorno:

| Variable | Descripción |
|----------|-------------|
| EMAIL_USUARIO | Cuenta de Gmail del remitente |
| EMAIL_PASSWORD | Contraseña de aplicación de Google |

Por seguridad, las credenciales no se almacenan
directamente en el código fuente.

Abrir el proyecto en IntelliJ IDEA, sincronizar las
dependencias de Maven y ejecutar la clase Main.java.

## 📸 Evidencias de funcionamiento

### Envío de correo electrónico

Prueba de conexión con Gmail mediante el protocolo SMTP.

![Envío inmediato](docs/images/envioInmediato.png)

### Envío automático programado

Prueba de envío automático de un correo electrónico
30 segundos después de iniciar la aplicación.

![Envío inmediato](docs/images/envioProgramado.png)

### Correo recibido

Confirmación de la recepción del mensaje en Gmail.

![Envío inmediato](docs/images/correoRecibido.png)

## 📌 Estado del proyecto

Actualmente, AutoMail se encuentra en desarrollo.

El sistema permite realizar envíos inmediatos y programados.
Los envíos automáticos requieren que la aplicación permanezca
en ejecución. Los datos todavía se almacenan en memoria.

Las próximas etapas estarán enfocadas en mejorar la interacción
con el usuario, implementar la persistencia de datos y
desarrollar una interfaz gráfica.

## 👨‍💻 Autor

**Juan Esteban Caicedo Mina**

Estudiante de Ingeniería de Sistemas y Computación  
Pontificia Universidad Javeriana Cali

- GitHub: [Estebannq](https://github.com/Estebannq)

---

Proyecto personal desarrollado con fines educativos,
orientado al fortalecimiento de habilidades en ingeniería
de software y desarrollo de aplicaciones con Java.