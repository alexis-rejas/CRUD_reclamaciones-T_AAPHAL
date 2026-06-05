# CRUD AAPHAL — Reclamaciones (Transaccional)
Aplicación de escritorio en Java Swing para gestionar reclamaciones.

**Esta es la tabla TRANSACCIONAL del proyecto AAPHAL, conectada a la BD compartida `aaphal_db`**

Proyecto de escritorio en Java (Swing) con conexión a MySQL a la base de datos compartida `aaphal_db` con los otros CRUDs.

---

## ✅ Requisitos — Instalar en orden

### 1. Java JDK 17
- Descargar: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
- Instalar y verificar en terminal:
  ```
  java -version
  ```
  Debe mostrar: `java version "17.x.x"`

### 2. IntelliJ IDEA Community (gratis)
- Descargar: https://www.jetbrains.com/idea/download/
- Instalar con opciones por defecto

### 3. Docker Desktop
- Descargar: https://www.docker.com/products/docker-desktop/
- Instalar y **abrirlo** antes de correr el proyecto
- Verificar en terminal:
  ```
  docker -v
  ```

### 4. MySQL Workbench (opcional, para ver la BD)
- Descargar: https://dev.mysql.com/downloads/workbench/
- Instalar con opciones por defecto

---

## 🚀 Pasos para correr el proyecto

### Paso 1 — Clonar el repositorio
Abrir terminal (PowerShell o CMD) y ejecutar:
```
git clone https://github.com/alexis-rejas/CRUD_reclamaciones-T_AAPHAL.git
cd CRUD_reclamaciones-T_AAPHAL
```

### Paso 2 — Levantar la base de datos con Docker
**IMPORTANTE**: La base de datos ya está levantada desde el sitio web Flask. Solo verifica que Docker Desktop esté abierto.

Si necesitas levantar manualmente (solo si no está corriendo):
```
cd ..\..\ASE252S2__T07__WP
docker-compose up -d
```
Esto levanta MySQL en el puerto **3307** con:
- Usuario: `aaphal_user`
- Contraseña: `aaphal1234`
- Base de datos: `aaphal_db`

### Paso 3 — Crear la tabla en la base de datos
**NOTA**: Las tablas ya están creadas en `aaphal_db` por el sitio web Flask. No necesitas hacer nada.

Si necesitas verificarlas, puedes conectarte con MySQL Workbench.

### Paso 4 — Abrir el proyecto en IntelliJ
1. Abrir IntelliJ IDEA
2. Clic en **Open**
3. Seleccionar la carpeta `CRUD_reclamaciones-T_AAPHAL`
4. Esperar a que Maven descargue las dependencias automáticamente

### Paso 5 — Correr el proyecto
1. En IntelliJ: **Build → Rebuild Project**
2. Luego: **Run → Run 'Main'**
3. Se abre la ventana del sistema

---

## 🔌 Conexión a MySQL Workbench (opcional)
Para ver los datos directamente en la base de datos compartida:

| Campo | Valor |
|---|---|
| Hostname | `127.0.0.1` |
| Port | `3307` |
| Username | `aaphal_user` |
| Password | `aaphal1234` |

Consulta para ver reclamaciones:
```sql
SELECT * FROM aaphal_db.reclamaciones;
```

---

## 📁 Estructura del proyecto
```
CRUD_reclamaciones-T_AAPHAL/
├── src/main/java/vallegrande/edu/pe/
│   ├── Main.java                # Punto de entrada
│   ├── controller/
│   │   └── ReclamacionController.java
│   ├── dao/
│   │   └── ReclamacionDAO.java
│   ├── model/
│   │   └── Reclamacion.java
│   ├── util/
│   │   └── DatabaseConnection.java
│   └── view/
│       ├── MainFrame.java
│       └── ReclamacionPanel.java
└── pom.xml                      # Dependencias Maven
```

---

## ⚙️ Dependencias (se descargan automáticamente con Maven)
- `mysql-connector-j 8.3.0` — Driver JDBC para MySQL
