# spring-apis-lab

## Descripción

Proyecto académico completo de APIs REST desarrollado con Spring Boot. Implementa 10 APIs independientes para la gestión de diferentes entidades, cada una con operaciones CRUD completas (GET, POST, PUT, PATCH, DELETE).

## Objetivo

Crear un proyecto académico funcional que demuestre el desarrollo de APIs REST con Spring Boot, incluyendo:
- Manejo de endpoints RESTful
- Códigos de estado HTTP apropiados
- Validación básica de datos
- Almacenamiento en memoria
- Pruebas con Postman

## Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.5**
- **Spring Web**
- **Maven** (gestión de dependencias y build)
- **Postman** (pruebas de APIs)

## Requisitos Previos

- JDK 17 o superior
- Maven 3.8+
- IDE compatible (VS Code, IntelliJ IDEA, NetBeans)
- Postman (para pruebas)

## Instalación

1. Clonar o descargar el proyecto
2. Navegar al directorio del proyecto:
   ```bash
   cd spring-apis-lab
   ```
3. Compilar el proyecto:
   ```bash
   mvn clean compile
   ```

## Cómo Ejecutar

### Desde terminal (Maven):
```bash
mvn spring-boot:run
```

### Desde IDE:
1. Abrir el proyecto en tu IDE preferido
2. Ejecutar la clase principal: `com.lab.apis.ApisApplication`
3. La aplicación iniciará en el puerto **8080**

## Puerto Utilizado

- **Puerto por defecto: 8080**
- URL base: `http://localhost:8080`

## Estructura del Proyecto

```
spring-apis-lab/
│
├── pom.xml
├── README.md
├── .gitignore
│
├── postman/
│   └── APIs REST - LaboratorioV.postman_collection.json
│
└── src/
    └── main/
        └── java/
            └── com/
                └── lab/
                    └── apis/
                        ├── ApisApplication.java
                        │
                        ├── controller/
                        │   ├── ProductoController.java
                        │   ├── EstudianteController.java
                        │   ├── LibroController.java
                        │   ├── EmpleadoController.java
                        │   ├── PeliculaController.java
                        │   ├── CursoController.java
                        │   ├── VehiculoController.java
                        │   ├── TareaController.java
                        │   ├── ClienteController.java
                        │   └── PedidoController.java
                        │
                        └── model/
                            ├── Producto.java
                            ├── Estudiante.java
                            ├── Libro.java
                            ├── Empleado.java
                            ├── Pelicula.java
                            ├── Curso.java
                            ├── Vehiculo.java
                            ├── Tarea.java
                            ├── Cliente.java
                            └── Pedido.java
```

## Lista de las 10 APIs

| # | API | Endpoint Base | Entidad |
|---|-----|---------------|---------|
| 1 | Productos | `/api/productos` | Producto |
| 2 | Estudiantes | `/api/estudiantes` | Estudiante |
| 3 | Libros | `/api/libros` | Libro |
| 4 | Empleados | `/api/empleados` | Empleado |
| 5 | Películas | `/api/peliculas` | Pelicula |
| 6 | Cursos | `/api/cursos` | Curso |
| 7 | Vehículos | `/api/vehiculos` | Vehiculo |
| 8 | Tareas | `/api/tareas` | Tarea |
| 9 | Clientes | `/api/clientes` | Cliente |
| 10 | Pedidos | `/api/pedidos` | Pedido |

## Endpoints de Cada API

Cada API implementa exactamente 6 operaciones:

| Operación | Método HTTP | Endpoint | Descripción |
|-----------|-------------|----------|-------------|
| Obtener todos | GET | `/api/{entidad}` | Retorna lista completa |
| Obtener por ID | GET | `/api/{entidad}/{id}` | Retorna un registro específico |
| Crear | POST | `/api/{entidad}` | Crea nuevo registro |
| Actualizar completo | PUT | `/api/{entidad}/{id}` | Actualiza todos los campos |
| Actualizar parcial | PATCH | `/api/{entidad}/{id}` | Actualiza solo campos enviados |
| Eliminar | DELETE | `/api/{entidad}/{id}` | Elimina un registro |

**Total: 10 APIs × 6 endpoints = 60 endpoints**

## Modelos de Datos

### Producto
```json
{
  "id": 1,
  "nombre": "Laptop HP Pavilion 15",
  "precio": 899.99,
  "categoria": "Electrónica"
}
```

### Estudiante
```json
{
  "id": 1,
  "nombre": "María",
  "apellido": "González",
  "carrera": "Ingeniería de Sistemas",
  "edad": 20
}
```

### Libro
```json
{
  "id": 1,
  "titulo": "Cien años de soledad",
  "autor": "Gabriel García Márquez",
  "genero": "Realismo mágico",
  "precio": 24.99
}
```

### Empleado
```json
{
  "id": 1,
  "nombre": "Juan Pérez",
  "puesto": "Desarrollador Senior",
  "salario": 4500.00,
  "departamento": "Tecnología"
}
```

### Pelicula
```json
{
  "id": 1,
  "titulo": "El Padrino",
  "director": "Francis Ford Coppola",
  "genero": "Drama/Crimen",
  "anio": 1972
}
```

### Curso
```json
{
  "id": 1,
  "nombre": "Programación Java",
  "descripcion": "Fundamentos de Java y POO",
  "creditos": 6,
  "modalidad": "Presencial"
}
```

### Vehiculo
```json
{
  "id": 1,
  "marca": "Toyota",
  "modelo": "Corolla",
  "anio": 2022,
  "precio": 25000.00
}
```

### Tarea
```json
{
  "id": 1,
  "titulo": "Completar informe mensual",
  "descripcion": "Redactar y enviar el informe de ventas",
  "prioridad": "Alta",
  "completada": false
}
```

### Cliente
```json
{
  "id": 1,
  "nombre": "Andrea",
  "apellido": "Morales",
  "correo": "andrea.morales@email.com",
  "telefono": "+503 7234-5678"
}
```

### Pedido
```json
{
  "id": 1,
  "cliente": "Andrea Morales",
  "producto": "Laptop HP Pavilion 15",
  "cantidad": 1,
  "total": 899.99,
  "estado": "PENDIENTE"
}
```

---

## Ejemplos de Uso

### POST - Crear registros

#### Producto
```bash
POST {{baseUrl}}/api/productos
Content-Type: application/json

{
  "nombre": "Nuevo Producto",
  "precio": 199.99,
  "categoria": "Electrónica"
}
```

#### Estudiante
```bash
POST {{baseUrl}}/api/estudiantes
Content-Type: application/json

{
  "nombre": "Nuevo",
  "apellido": "Estudiante",
  "carrera": "Ingeniería",
  "edad": 21
}
```

#### Libro
```bash
POST {{baseUrl}}/api/libros
Content-Type: application/json

{
  "titulo": "Nuevo Libro",
  "autor": "Autor Ejemplo",
  "genero": "Ficción",
  "precio": 19.99
}
```

#### Empleado
```bash
POST {{baseUrl}}/api/empleados
Content-Type: application/json

{
  "nombre": "Nuevo Empleado",
  "puesto": "Desarrollador",
  "salario": 3500.00,
  "departamento": "Tecnología"
}
```

#### Película
```bash
POST {{baseUrl}}/api/peliculas
Content-Type: application/json

{
  "titulo": "Nueva Película",
  "director": "Director Ejemplo",
  "genero": "Acción",
  "anio": 2024
}
```

#### Curso
```bash
POST {{baseUrl}}/api/cursos
Content-Type: application/json

{
  "nombre": "Nuevo Curso",
  "descripcion": "Descripción del curso",
  "creditos": 4,
  "modalidad": "Virtual"
}
```

#### Vehículo
```bash
POST {{baseUrl}}/api/vehiculos
Content-Type: application/json

{
  "marca": "Marca",
  "modelo": "Modelo",
  "anio": 2024,
  "precio": 30000.00
}
```

#### Tarea
```bash
POST {{baseUrl}}/api/tareas
Content-Type: application/json

{
  "titulo": "Nueva Tarea",
  "descripcion": "Descripción de la tarea",
  "prioridad": "Media",
  "completada": false
}
```

#### Cliente
```bash
POST {{baseUrl}}/api/clientes
Content-Type: application/json

{
  "nombre": "Nuevo",
  "apellido": "Cliente",
  "correo": "nuevo@email.com",
  "telefono": "+503 1234-5678"
}
```

#### Pedido
```bash
POST {{baseUrl}}/api/pedidos
Content-Type: application/json

{
  "cliente": "Cliente Ejemplo",
  "producto": "Producto Ejemplo",
  "cantidad": 1,
  "total": 100.00,
  "estado": "PENDIENTE"
}
```

---

### PUT - Actualización Completa

Ejemplo para Producto (aplica similar para todas):
```bash
PUT {{baseUrl}}/api/productos/1
Content-Type: application/json

{
  "nombre": "Producto Actualizado",
  "precio": 299.99,
  "categoria": "Electrónica"
}
```

---

### PATCH - Actualización Parcial

#### Productos, Estudiantes, Libros, Empleados, Películas, Cursos, Vehículos, Clientes
```bash
PATCH {{baseUrl}}/api/productos/1
Content-Type: application/json

{
  "precio": 249.99
}
```

#### Tareas (solo campo `completada`)
```bash
PATCH {{baseUrl}}/api/tareas/1
Content-Type: application/json

{
  "completada": true
}
```

#### Pedidos (solo campo `estado`)
```bash
PATCH {{baseUrl}}/api/pedidos/1
Content-Type: application/json

{
  "estado": "ENVIADO"
}
```

Estados válidos para pedidos: `PENDIENTE`, `ENVIADO`, `ENTREGADO`, `CANCELADO`

---

### GET - Obtener datos

#### Obtener todos
```bash
GET {{baseUrl}}/api/productos
GET {{baseUrl}}/api/estudiantes
GET {{baseUrl}}/api/libros
... (igual para las demás)
```

#### Obtener por ID (usar IDs existentes 1-5)
```bash
GET {{baseUrl}}/api/productos/1
GET {{baseUrl}}/api/estudiantes/2
GET {{baseUrl}}/api/libros/3
... (igual para las demás)
```

---

### DELETE - Eliminar
```bash
DELETE {{baseUrl}}/api/productos/1
DELETE {{baseUrl}}/api/estudiantes/2
... (igual para las demás)
```

---

## Ejemplos de Respuestas

### Éxito - 200 OK
```json
{
  "id": 1,
  "nombre": "Laptop HP Pavilion 15",
  "precio": 899.99,
  "categoria": "Electrónica"
}
```

### Creado - 201 CREATED
```json
{
  "id": 6,
  "nombre": "Nuevo Producto",
  "precio": 199.99,
  "categoria": "Electrónica"
}
```

### Sin Contenido - 204 NO CONTENT
(Respuesta vacía al eliminar exitosamente)

### Error - 400 BAD REQUEST
```json
{
  "timestamp": "2024-01-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "path": "/api/productos"
}
```

### Error - 404 NOT FOUND
```json
{
  "timestamp": "2024-01-15T10:30:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/productos/999"
}
```

---

## Instrucciones para Postman

### 1. Importar la Colección

1. Abrir **Postman**
2. Clic en **Import** (esquina superior izquierda)
3. Seleccionar **File** → **Upload Files**
4. Navegar a: `spring-apis-lab/postman/APIs REST - LaboratorioV.postman_collection.json`
5. Clic en **Import**

### 2. Configurar Variable de Entorno

La colección usa la variable `{{baseUrl}}` con valor por defecto:
- **http://localhost:8080**

Para cambiar el puerto:
1. Clic en la colección → **Variables**
2. Modificar `baseUrl` al nuevo valor (ej: `http://localhost:9090`)
3. Guardar

### 3. Estructura de la Colección

```
APIs REST - LaboratorioV
│
├── 01 Productos
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 02 Estudiantes
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 03 Libros
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 04 Empleados
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 05 Películas
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 06 Cursos
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 07 Vehículos
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 08 Tareas
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
├── 09 Clientes
│   ├── GET todos
│   ├── GET por ID
│   ├── POST
│   ├── PUT
│   ├── PATCH
│   └── DELETE
│
└── 10 Pedidos
    ├── GET todos
    ├── GET por ID
    ├── POST
    ├── PUT
    ├── PATCH
    └── DELETE
```

**Total: 60 solicitudes listas para ejecutar**

### 4. Ejecutar Pruebas

1. Iniciar la aplicación Spring Boot (`mvn spring-boot:run`)
2. En Postman, seleccionar cualquier solicitud
3. Clic en **Send**
4. Verificar respuesta (Status: 200 OK, 201 Created, 204 No Content, 404 Not Found, etc.)

### 5. Flujo de Prueba Sugerido

Para cada API:
1. **GET todos** - Verificar 5 registros iniciales
2. **GET por ID** - Probar con ID 1, 2, 3, 4, 5
3. **POST** - Crear nuevo registro
4. **GET por ID** - Verificar creado con nuevo ID
5. **PUT** - Actualizar completamente
6. **PATCH** - Actualizar parcialmente
7. **DELETE** - Eliminar registro
8. **GET por ID** - Verificar 404

---

## Datos Iniciales

Cada API inicia con **mínimo 5 registros realistas**:

| API | Registros Iniciales |
|-----|---------------------|
| Productos | 5 |
| Estudiantes | 5 |
| Libros | 5 |
| Empleados | 5 |
| Películas | 5 |
| Cursos | 5 |
| Vehículos | 5 |
| Tareas | 5 |
| Clientes | 5 |
| Pedidos | 5 |
| **Total** | **50+** |

---

## Códigos HTTP Utilizados

| Código | Significado | Cuándo se usa |
|--------|-------------|---------------|
| 200 | OK | GET exitoso, PUT/PATCH exitoso |
| 201 | CREATED | POST exitoso |
| 204 | NO CONTENT | DELETE exitoso |
| 400 | BAD REQUEST | Datos inválidos en POST/PUT |
| 404 | NOT FOUND | ID inexistente en GET/PUT/PATCH/DELETE |

---

## Manejo de Errores

- **ID inexistente**: Retorna 404 NOT FOUND (no 500 Internal Server Error)
- **Datos inválidos**: Retorna 400 BAD REQUEST
- **Validación básica**: Campos requeridos no vacíos en POST

---

## Generación de IDs

- IDs se generan automáticamente con `AtomicLong` (thread-safe)
- No hay duplicación de IDs
- Al crear (POST), el ID se asigna automáticamente

---

## Notas Académicas

- **Almacenamiento en memoria**: Usa `ArrayList` (sin base de datos externa)
- **Simplicidad**: Código limpio, legible, sin capas innecesarias
- **Estándares**: Nombres de clases, atributos y endpoints según especificación
- **Sin autenticación/JWT/DB**: Enfoque puramente académico en APIs REST

---

## Autor

Proyecto académico - Laboratorio de APIs REST con Spring Boot