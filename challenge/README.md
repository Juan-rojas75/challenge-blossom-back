# 🛒 Blossom Shop — Backend

Este proyecto implementa el **backend** de una tienda sencilla con autenticación JWT y arquitectura **Hexagonal**.  
Desarrollado con **Spring Boot + Maven + Java 17**.

---

## 🚀 Funcionalidades

- **Autenticación** con registro y login usando JWT.
- CRUD básico de **Productos**.
- Creación y consulta de **Órdenes** asociadas a usuarios.
- Arquitectura **Hexagonal** (dominio, aplicación, infraestructura).
- Persistencia en **PostgreSQL** (configurable vía `docker-compose`).
- Manejo de **DTOs** y respuestas unificadas.
- Documentado y listo para tests unitarios (80%+ cobertura).

---

## 🏗️ Arquitectura de carpetas

```
backend/
├── src/main/java/com/blossom/challenge/
│   ├── api/                  # Controladores REST
│   ├── api/dto/              # DTOs para requests/responses
│   ├── application/service/  # Casos de uso / lógica de negocio
│   ├── domain/model/         # Entidades del dominio
│   ├── domain/repository/    # Interfaces de repositorios
│   ├── infrastructure/
│   │   ├── repository/       # Implementaciones JPA
│   │   └── security/         # Config JWT y filtros
│   └── ChallengeApplication.java
├── src/test/java/...         # Tests unitarios
└── pom.xml
```

---

## ⚡ Requisitos

- **Java 17+**
- **Maven 3.9+**
- **Docker y Docker Compose** (opcional para levantar DB)
- **Postman** (opcional para probar API)

---

## 🔧 Configuración rápida

1. Clonar repositorio:

```bash
git clone https://github.com/tuusuario/shop-blossom-backend.git
cd shop-blossom-backend
```

2. Levantar base de datos con Docker:

```bash
docker-compose up -d
```

Esto levanta un contenedor PostgreSQL con datos iniciales.

3. Configurar `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/blossom
spring.datasource.username=blossom
spring.datasource.password=blossom
jwt.secret=tu_clave_secreta
jwt.expiration=86400000
```

4. Compilar y correr:

```bash
mvn spring-boot:run
```

API disponible en:  
👉 `http://localhost:8080/api`

---

## 🔑 Endpoints principales

### Auth
| Método | Endpoint         | Descripción            |
|--------|-----------------|------------------------|
| POST   | /api/auth/register | Registro de usuario    |
| POST   | /api/auth/login    | Login y obtención JWT  |

### Productos
| Método | Endpoint              | Descripción                |
|--------|----------------------|----------------------------|
| POST   | /api/products         | Crear producto             |
| GET    | /api/products         | Listar productos           |
| GET    | /api/products/search  | Buscar productos filtrados |
| DELETE | /api/products/{id}    | Eliminar producto          |

### Órdenes
| Método | Endpoint       | Descripción                         |
|--------|---------------|-------------------------------------|
| POST   | /api/orders    | Crear orden (requiere JWT)          |
| GET    | /api/orders/my | Listar órdenes del usuario logueado |

---

## 🧪 Tests

Ejecutar tests con cobertura:

```bash
mvn clean test
```

Reporte HTML: `target/site/jacoco/index.html`

---

## 🌐 Herramientas externas

- **Postman collection** incluida (`postman_collection.json`).
- **Docker Compose** para base de datos lista.
