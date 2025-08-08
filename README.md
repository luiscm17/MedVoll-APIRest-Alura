# 🏥 MedVoll - API REST

API REST para la gestión de una clínica médica desarrollada con Spring Boot 3.5.4. Este proyecto forma parte del curso de Alura sobre desarrollo de APIs REST con Java y Spring Boot.

## 🚀 Características

- Gestión de médicos y pacientes
- Autenticación JWT
- Validación de datos
- Migraciones con Flyway
- Documentación de la API
- Seguridad con Spring Security
- Base de datos MySQL

## 🛠️ Tecnologías

- **Java 24**
- **Spring Boot 3.5.4**
  - Spring Web
  - Spring Data JPA
  - Spring Security
  - Spring Validation
  - Spring Boot Actuator
- **MySQL 8.0+**
- **Flyway** para migraciones de base de datos
- **JWT** para autenticación
- **Lombok** para reducir código boilerplate
- **Maven** como gestor de dependencias

## 📋 Requisitos Previos

- Java 24 o superior
- MySQL 8.0 o superior
- Maven 3.8+
- Git

## 🚀 Configuración Inicial

1. **Clonar el repositorio**

   ```bash
   git clone https://github.com/tu-usuario/MedVoll-APIRest-Alura.git
   cd MedVoll-APIRest-Alura
   ```

2. **Configurar la base de datos**
   - Crear una base de datos MySQL llamada `medvoll_db`
   - Configurar las credenciales en `src/main/resources/application.properties`

3. **Ejecutar migraciones**
   Las migraciones de Flyway se ejecutarán automáticamente al iniciar la aplicación.

4. **Construir y ejecutar la aplicación**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   La aplicación estará disponible en: <http://localhost:8080>

## 🔐 Autenticación

La API utiliza autenticación JWT. Para autenticarte:

1. Realiza una petición POST a `/login` con el siguiente cuerpo:

   ```json
   {
     "login": "usuario@ejemplo.com",
     "clave": "tu_contraseña"
   }
   ```

2. Usa el token JWT devuelto en el encabezado `Authorization: Bearer <token>`

## 📚 Documentación de la API

La documentación de la API estará disponible en:

- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI: <http://localhost:8080/v3/api-docs>

## 📋 Endpoints Principales

### 🔐 Autenticación

- `POST /login` - Iniciar sesión

### 👨‍⚕️ Médicos

- `GET /medicos` - Listar todos los médicos (paginado)
- `POST /medicos` - Registrar nuevo médico
- `GET /medicos/{id}` - Obtener médico por ID
- `PUT /medicos` - Actualizar datos del médico
- `DELETE /medicos/{id}` - Desactivar médico (borrado lógico)

### 👥 Pacientes

- `GET /pacientes` - Listar todos los pacientes (paginado)
- `POST /pacientes` - Registrar nuevo paciente
- `GET /pacientes/{id}` - Obtener paciente por ID
- `PUT /pacientes` - Actualizar datos del paciente
- `DELETE /pacientes/{id}` - Desactivar paciente (borrado lógico)

## 🧪 Testing

Para ejecutar las pruebas unitarias:

```bash
mvn test
```

## 🛠️ Variables de Entorno

| Variable        | Descripción                     | Valor por defecto |
|----------------|--------------------------------|------------------|
| JWT_SECRET    | Clave secreta para JWT         | 12345678         |
| DB_URL        | URL de la base de datos        | jdbc:mysql://localhost/medvoll_db |
| DB_USERNAME   | Usuario de la base de datos    | root             |
| DB_PASSWORD   | Contraseña de la base de datos | 0000             |

## 📊 Estructura del Proyecto

```yml
src/main/java/com/medvoll/api/
├── controller/           # Controladores REST
│   ├── MedicoController.java
│   ├── PacienteController.java
│   └── AutenticacionController.java
├── domain/               # Dominio y lógica de negocio
│   ├── medico/           # Entidades y DTOs de médicos
│   ├── paciente/         # Entidades y DTOs de pacientes
│   ├── usuario/          # Gestión de usuarios y autenticación
│   └── direccion/        # Entidad de dirección compartida
├── infra/
│   ├── security/         # Configuración de seguridad
│   └── exceptions/       # Manejo de excepciones globales
└── ApiApplication.java   # Punto de entrada de la aplicación
```

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

## 🤝 Contribución

Las contribuciones son bienvenidas. Por favor, lee las [pautas de contribución](CONTRIBUTING.md) antes de enviar un pull request.

## 📧 Contacto

¿Preguntas o comentarios? Por favor, abre un issue o contáctame en [tu-email@ejemplo.com](mailto:tu-email@ejemplo.com)

---
