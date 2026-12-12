# 📦 StockManager

Aplicación de escritorio para la gestión de inventarios, desarrollada en Java con Swing y Maven.

Proyecto personal desarrollado como parte de mi portfolio de Desarrollo de Aplicaciones Multiplataforma (DAM).

## 🚀 Funcionalidades

- Registro de nuevos productos.
- Consulta, edición y eliminación de productos (CRUD).
- Búsqueda por nombre y categoría en tiempo real.
- Almacenamiento persistente mediante archivos JSON.
- Control de productos con stock bajo.
- Cálculo del valor total del inventario.
- Panel de estadísticas actualizado automáticamente.
- Exportación del inventario a CSV compatible con Excel.
- Validación de datos introducidos por el usuario.

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Java Swing | Interfaz gráfica |
| Maven | Gestión de dependencias y compilación |
| Gson | Serialización y deserialización JSON |
| JSON | Almacenamiento de datos |
| CSV | Exportación del inventario |
| Eclipse | Entorno de desarrollo |
| Git y GitHub | Control de versiones |

## 📂 Arquitectura del proyecto

```text
com.fran.stockmanager
├── Main.java
├── modelo
│   └── Producto.java
├── datos
│   └── ProductoDAO.java
├── vista
│   ├── VentanaPrincipal.java
│   └── VentanaProducto.java
└── utilidades
    └── ExportadorCSV.java
```

El proyecto separa el modelo de datos, la persistencia, la interfaz gráfica y las clases de utilidad para facilitar su mantenimiento.

## 💻 Instalación y ejecución

### Requisitos

- Java 21 o superior.
- Maven, únicamente si se desea compilar el código fuente.

### Ejecutar la aplicación

Descarga el archivo JAR cuando esté disponible en el apartado Releases del repositorio.

```bash
java -jar stockmanager-1.0.0.jar
```

### Compilar desde el código fuente

```bash
mvn clean package
```

El ejecutable se generará dentro de la carpeta `target`.

Los datos del inventario se guardan automáticamente en el archivo `productos.json` del directorio de trabajo.

## 📚 Conocimientos aplicados

- Programación orientada a objetos.
- Operaciones CRUD.
- Gestión de archivos.
- Serialización y deserialización.
- Manejo de excepciones.
- Programación orientada a eventos.
- Desarrollo de interfaces gráficas.
- Gestión de dependencias con Maven.

## 👨‍💻 Autor

**Francisco Pérez**

Estudiante de Desarrollo de Aplicaciones Multiplataforma (DAM).

GitHub: https://github.com/Moongoliito

---

Proyecto desarrollado con fines educativos y como parte de mi portfolio personal.