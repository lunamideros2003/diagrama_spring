# Universidad API - Endpoints

## 1. Crear Estudiante
POST http://localhost:8080/api/personas
{
  "nombre": "Juan Perez",
  "correo": "juan@university.edu",
  "tipo": "ESTUDIANTE",
  "parametro": "EST001",
  "password": "123456"
}

## 2. Crear Profesor
POST http://localhost:8080/api/personas
{
  "nombre": "Maria Garcia",
  "correo": "maria@university.edu",
  "tipo": "PROFESOR",
  "parametro": "Matematicas",
  "password": "abcdef"
}

## 3. Crear Administrativo
POST http://localhost:8080/api/personas
{
  "nombre": "Carlos Lopez",
  "correo": "carlos@university.edu",
  "tipo": "ADMINISTRATIVO",
  "parametro": "RecursosHumanos",
  "password": "admin123"
}

## 4. Listar Todas las Personas
GET http://localhost:8080/api/personas

## 5. Listar por Tipo
GET http://localhost:8080/api/personas?tipo=ESTUDIANTE

## 6. Login
POST http://localhost:8080/api/personas/login
{
  "usuario": "juan@university.edu",
  "password": "123456"
}

## 7. Enviar Notificación
POST http://localhost:8080/api/personas/notificar
{
  "correo": "juan@university.edu",
  "mensaje": "Inscripciones abiertas"
}

## 8. Aprobar Solicitud
POST http://localhost:8080/api/personas/aprobar
{
  "codigoSolicitud": "SOL-001"
}

## 9. Evaluar Estudiante
POST http://localhost:8080/api/personas/evaluar
{
  "codigoEstudiante": "EST001",
  "nota": 4.5
}
