# Gestión de Inventarios - Sistema de Registro de Productos

Aplicación web full-stack para la gestión de productos de un inventario, desarrollada con Java Spring Boot y Angular.

## Arquitectura

- **Backend:** Java 17+ / Spring Boot 3.2 / Gradle (Kotlin DSL)
- **Frontend:** Angular 17 (Standalone Components) / Bootstrap 5
- **Base de Datos:** PostgreSQL

## Requisitos Previos

### Software necesario

| Software | Versión mínima | Descarga |
|-----------|---------------|----------|
| Java JDK | 17 | https://adoptium.net/ |
| Node.js | 18+ | https://nodejs.org/ |
| npm | 9+ | https://www.npmjs.com/ |
| Angular CLI | 17+ | `npm install -g @angular/cli` |
| PostgreSQL | 14+ | https://www.postgresql.org/ |
| Gradle | 8+ | https://gradle.org/ |

## Pasos de Instalación y Despliegue

### 1. Base de Datos - PostgreSQL

```bash
# Conectar a PostgreSQL
psql -U postgres

# Crear la base de datos
CREATE DATABASE gestion_inventarios;

# Verificar que se creó correctamente
\l

# Salir de psql
\q
```

### 2. Backend - Spring Boot

```bash
# Navegar al directorio del backend
cd backend

# Limpiar y compilar el proyecto
./gradlew clean build

# Ejecutar la aplicación
./gradlew bootRun
```

La API estará disponible en: `http://localhost:8080`

#### Endpoints de la API

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/v1/productos` | Listar todos los productos |
| GET | `/api/v1/productos/{id}` | Obtener producto por ID |
| POST | `/api/v1/productos` | Crear nuevo producto |
| PUT | `/api/v1/productos/{id}` | Actualizar producto |
| DELETE | `/api/v1/productos/{id}` | Eliminar producto |

### 3. Frontend - Angular

```bash
# Navegar al directorio del frontend
cd frontend

# Instalar dependencias
npm install

# Ejecutar el servidor de desarrollo
ng serve
```

La aplicación estará disponible en: `http://localhost:4200`

## Estructura del Proyecto

```
gestion-inventarios/
├── backend/                          # Aplicación Spring Boot
│   ├── src/main/java/com/iscodem/gestioninventarios/
│   │   ├── config/                    # Configuraciones (CORS)
│   │   ├── controller/                # Controladores REST
│   │   ├── model/entity/             # Entidades JPA
│   │   ├── dto/                       # Objetos de transferencia
│   │   ├── repository/               # Repositorios JPA
│   │   ├── service/                   # Servicios y lógica de negocio
│   │   ├── exception/                 # Manejo de excepciones
│   │   └── auditoria/                 # Configuración de auditoría
│   ├── src/main/resources/
│   │   ├── application.yml           # Configuración de la app
│   │   └── schema.sql                 # DDL de la base de datos
│   ├── build.gradle.kts               # Configuración de Gradle
│   └── settings.gradle.kts
│
├── frontend/                          # Aplicación Angular
│   ├── src/
│   │   ├── app/
│   │   │   ├── components/           # Componentes UI
│   │   │   ├── models/               # Interfaces TypeScript
│   │   │   ├── services/             # Servicios HTTP
│   │   │   └── environments/         # Configuración de entornos
│   │   ├── styles.css                # Estilos globales
│   │   └── index.html
│   ├── angular.json                   # Configuración de Angular
│   └── package.json
│
└── README.md
```

## Configuración

### Backend (application.yml)

La configuración de la base de datos se encuentra en `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/gestion_inventarios
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver
```

### Frontend (environment.ts)

La URL de la API se configura en `frontend/src/app/environments/environment.ts`:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api/v1/productos'
};
```

## Modelo de Datos

### Tabla: productos

| Columna | Tipo | Restricciones |
|---------|------|---------------|
| id | BIGSERIAL | PRIMARY KEY |
| nombre | VARCHAR(255) | NOT NULL |
| descripcion | TEXT | NULL |
| precio | NUMERIC(10,2) | NOT NULL |
| stock | INT | NOT NULL |
| fecha_creacion | TIMESTAMPTZ | NOT NULL, DEFAULT CURRENT_TIMESTAMP |
| fecha_actualizacion | TIMESTAMPTZ | NULL |
| usuario_creacion | VARCHAR(50) | NOT NULL |
| usuario_actualizacion | VARCHAR(50) | NULL |

## Scripts de Verificación

### Probar la API con cURL

```bash
# Listar productos
curl http://localhost:8080/api/v1/productos

# Crear un producto
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Producto Test","precio":99.99,"stock":10,"usuarioCreacion":"admin"}'

# Obtener producto por ID
curl http://localhost:8080/api/v1/productos/1

# Actualizar producto
curl -X PUT http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Producto Actualizado","precio":149.99,"stock":20,"usuarioCreacion":"admin"}'

# Eliminar producto
curl -X DELETE http://localhost:8080/api/v1/productos/1
```

## Troubleshooting

### Error de conexión a PostgreSQL

Verificar que PostgreSQL esté ejecutándose y que las credenciales sean correctas.

```bash
# Verificar estado de PostgreSQL (Linux/Mac)
pg_isready

# Verificar estado de PostgreSQL (Windows)
sc query postgresql-x64-14
```

### Puerto ya en uso

Si el puerto 8080 o 4200 está en uso, detener el proceso o cambiar la configuración.

```bash
# Verificar qué proceso usa el puerto 8080
netstat -ano | findstr :8080
```

## Licencia

Proyecto de demostración - Iscodem 2024
