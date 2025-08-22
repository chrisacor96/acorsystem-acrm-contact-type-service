# AcorSystem - Contact Type Service

Microservicio para la gestión de **tipos de contacto** dentro del sistema **Acor Customer Relationship Manager (ACRM)**.  
Este servicio expone endpoints RESTful para crear, consultar, actualizar y eliminar tipos de contacto.

---

## 🚀 Tecnologías utilizadas
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **MySQL 8**
- **Hibernate**
- **Docker & Docker Compose**
- **Swagger / OpenAPI 3**

---

## 📂 Estructura del proyecto (Hexagonal Architecture)


```
src
├── main
│ ├── java/com/acorsystem/acrm/contact/type/service
│ │ ├── application
│ │ │ ├──  usecase
│ │ │ │  └── impl
│ │ ├── domain
│ │ │ ├── model
│ │ │ └── port
│ │ └── infrastructure
│ │ │ ├── config
│ │ │ ├── controller
│ │ │ │ ├── dto
│ │ │ │ │ ├── mapper
│ │ │ │ │ ├── request
│ │ │ │ │ └── response
│ │ │ │ └── handler
│ │ │ ├── persistence
│ │ │ │ ├── adapter
│ │ │ │ ├── entity
│ │ │ │ ├── mapper
│ │ │ │ └── repository
│ └── resources
│ ├── application.yml
│ ├── application-dev.yml
│ ├── application-prod.yml
│ └── application-test.yml
```

---

## ⚙️ Configuración

Este servicio utiliza variables de entorno que se cargan desde el archivo **`.env`**.

Ejemplo de configuración mínima:

```env
DATABASE_URL=jdbc:mysql://mysql:3306/acrm_db
DATABASE_USERNAME=root
DATABASE_PASSWORD=admin123
```

> ⚠️ Nota: No subas el archivo `.env` a GitHub, ya que contiene credenciales sensibles.

---

## 🐳 Docker Compose

Para levantar la base de datos MySQL y el microservicio, utiliza:

```bash
docker compose up --build
```

Esto levantará:

- Un contenedor **MySQL** en el puerto 3306.
- El microservicio **contact-type-service** en el puerto 8080.

Ejemplo de `docker-compose.yml`:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: acrm-mysql
    ports:
      - "3307:3306"
    environment:
      MYSQL_ROOT_PASSWORD: admin123
      MYSQL_DATABASE: acrm_db
    volumes:
      - mysql-data:/var/lib/mysql
    networks:
      - acrm-network

  contact-type-service:
    image: contact-type-service:latest
    build: .
    ports:
      - "8080:8080"
    environment:
      DATABASE_URL: jdbc:mysql://mysql:3306/acrm_db
      DATABASE_USERNAME: root
      DATABASE_PASSWORD: admin123
    depends_on:
      - mysql
    networks:
      - acrm-network

volumes:
  mysql-data:

networks:
  acrm-network:
    driver: bridge
```

---

## 📡 Endpoints principales

### 1. Obtener todos los tipos de contacto

**Request:**
```bash
curl --location 'http://localhost:8080/acorsystem-acrm-contact-type-service/api/contact-types'
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Cliente Potencial",
    "description": "Descripcion de Cliente Potencial",
    "createdUser": "Christian",
    "createdDate": "2025-08-22T19:11:05.016609",
    "updatedUser": null,
    "updatedDate": null,
    "status": true
  }
]
```

### 2. Obtener un tipo de contacto por ID

**Request:**
```bash
curl --location 'http://localhost:8080/acorsystem-acrm-contact-type-service/api/contact-types/1'
```

**Response:**
```json

{
 "id": 1,
 "name": "Cliente Potencial",
 "description": "Descripcion de Cliente Potencial",
 "createdUser": "Christian",
 "createdDate": "2025-08-22T19:11:05.016609",
 "updatedUser": null,
 "updatedDate": null,
 "status": true
}

```
### 3. Crear un tipo de contacto

**Request:**
```bash
curl --location 'http://localhost:8080/acorsystem-acrm-contact-type-service/api/contact-types' \
--header 'Content-Type: application/json' \
--data '{
  "name" : "Cliente Potencial",
  "description" : "Descripcion de Cliente Potencial",
  "status" : true
}'
```

**Response:**
```json
{
    "id": 2,
    "name": "Cliente Nuevo",
    "description": "Nuevo tipo de cliente",
    "createdUser": "Christian",
    "createdDate": "2025-08-22T19:15:00.000",
    "updatedUser": null,
    "updatedDate": null,
    "status": true
}
```

### 4. Actualizar un tipo de contacto

**Request:**
```bash
curl --location --request PUT 'http://localhost:8080/acorsystem-acrm-contact-type-service/api/contact-types/1' \
--header 'Content-Type: application/json' \
--data '{
  "id": 1,
  "name": "Cliente Potencial 2",
  "description": "Descripcion de Cliente Potencial",
  "createdUser": "Christian",
  "createdDate": "2025-08-16T19:28:26.723012",
  "updatedUser": null,
  "updatedDate": null,
  "status": false
}'
```

**Response:**
```json
{
    "id": 2,
    "name": "Cliente Actualizado",
    "description": "Tipo de cliente actualizado",
    "createdUser": "Christian",
    "createdDate": "2025-08-22T19:15:00.000",
    "updatedUser": "Christian",
    "updatedDate": "2025-08-22T19:20:00.000",
    "status": true
}
```

### 5. Eliminar un tipo de contacto

**Request:**
```bash
curl --location --request DELETE 'http://localhost:8080/acorsystem-acrm-contact-type-service/api/contact-types/3'
```

**Response:**
```json
{
    "message": "Tipo de contacto eliminado correctamente"
}
```

---
## 📖 Swagger / OpenAPI

Este servicio expone la documentación de su API REST a través de **Swagger UI**:

- **Swagger UI:** [http://localhost:8080/acorsystem-acrm-contact-type-service/swagger-ui/index.html](http://localhost:8080/acorsystem-acrm-contact-type-service/swagger-ui/index.html)
- **OpenAPI Docs:** [http://localhost:8080/acorsystem-acrm-contact-type-service/v3/api-docs](http://localhost:8080/acorsystem-acrm-contact-type-service/v3/api-docs)

### ℹ️ Información principal del API
- **Título:** ACRM - Contact Type Service API
- **Descripción:** Microservicio para la gestión de tipos de contacto en el CRM de Acor System
- **Versión:** 1.0.0
- **Contacto:** soporte@acorsystem.com
- **Licencia:** Apache 2.0

---

## 📜 Licencia

Este proyecto es parte del ecosistema **AcorSystem**.  
Uso interno y privado. 🚀