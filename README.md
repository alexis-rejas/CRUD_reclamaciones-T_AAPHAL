# CRUD AAPHAL - Reclamaciones (Transaccional)

Aplicación de escritorio en Java Swing para gestionar reclamaciones de la Asociación de Agricultores de Palta (AAPHAL).

**Esta es la tabla TRANSACCIONAL vinculada a la tabla maestra `tipos_reclamo`**

## 📋 Características

### CRUD Transaccional - Reclamaciones
- ✅ Crear reclamaciones (con FK a tipos_reclamo)
- ✅ Listar reclamaciones con JOIN a tabla maestra
- ✅ Editar estado, respuesta y datos
- ✅ Eliminar reclamaciones
- ✅ Filtrar por estado (pendiente, en_proceso, resuelto)
- ✅ Filtrar por tipo de reclamo

### Base de Datos Compartida
- ✅ **MISMA BD** que el sitio web (aaphal_db)
- ✅ **MISMA BD** que el CRUD maestro (tipos_reclamo)
- ✅ Integridad referencial con FK
- ✅ JOINs con tabla maestra

## 🛠️ Requisitos

- Java 11+
- Maven 3.6+
- MySQL 8.0+
- IntelliJ IDEA

## 📦 Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/alexis-rejas/CRUD_reclamaciones-T_AAPHAL.git
cd CRUD_reclamaciones-T_AAPHAL
```

2. Instala dependencias:
```bash
mvn clean install
```

3. **IMPORTANTE:** Verifica que apunta a la MISMA BD en `DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://127.0.0.1:3307/aaphal_db";
private static final String USER = "aaphal_user";
private static final String PASSWORD = "aaphal1234";
```

4. Ejecuta:
```bash
mvn exec:java@run
```

O desde IntelliJ: Click derecho en `Main.java` → Run 'Main.main()'

## 📁 Estructura

```
src/main/java/vallegrande/edu/pe/
├── Main.java
├── controller/
│   └── ReclamacionController.java
├── dao/
│   └── ReclamacionDAO.java
├── model/
│   └── Reclamacion.java
├── util/
│   └── DatabaseConnection.java
└── view/
    ├── MainFrame.java
    └── panels/
        └── ReclamacionPanel.java
```

## 🗄️ Base de Datos

Usa la tabla transaccional:

```sql
CREATE TABLE reclamaciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    tipo_reclamo_id INT NOT NULL,          -- FK a tabla maestra
    descripcion TEXT NOT NULL,
    estado VARCHAR(50) DEFAULT 'pendiente',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_resolucion DATETIME NULL,
    respuesta TEXT NULL,
    FOREIGN KEY (tipo_reclamo_id) REFERENCES tipos_reclamo(id)
);
```

## 🔗 Relación con otras aplicaciones

- 🌐 **Sitio Web (Flask):** Usa misma BD para formularios
- 💻 **CRUD Maestro (Java):** Gestiona tipos_reclamo en misma BD
- 📊 **Este CRUD:** Gestiona reclamaciones (tabla transaccional)

**TODOS conectados a: `aaphal_db`**

## 👥 Autor

Alexis Rejas - Universidad VallGrande

## 📄 Licencia

Proyecto educativo - AAPHAL 2026
