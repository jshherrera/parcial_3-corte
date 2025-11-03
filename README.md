# 📚 Sistema de Gestión de Biblioteca – Parcial Final

## 🧠 Descripción general
Este proyecto implementa un **Sistema de Gestión de Biblioteca** en **Java**, desarrollado como parte del taller práctico del **Parcial Final de Programación Orientada a Objetos (POO)**.  
El sistema permite registrar libros y usuarios, realizar y devolver préstamos, controlar multas por retrasos y generar reportes básicos.

La aplicación se ejecuta por consola y aplica los conceptos de:
- **Programación Orientada a Objetos (OOP)**
- **Tipos primitivos vs Clases Wrapper**
- **Manejo de excepciones personalizadas**
- **Validaciones y reglas de negocio**
- **Colecciones y Streams**
- **Sincronización (synchronized) y AtomicInteger**

---

## 🎯 Objetivos del sistema
Desarrollar un sistema capaz de:
1. Gestionar libros con control de disponibilidad.
2. Registrar usuarios y validar correos electrónicos.
3. Realizar préstamos con límite de 3 libros por usuario.
4. Calcular multas de $500 por día de retraso.
5. Generar reportes:
   - Usuarios con multas pendientes.
   - Top 5 libros más prestados.

---

## ⚙️ Estructura del proyecto

```
📁 biblioteca/
│
├── DatosInvalidosException.java
├── LibroNoDisponibleException.java
├── UsuarioSinCupoException.java
│
├── EstadoPrestamo.java
│
├── Libro.java
├── Usuario.java
├── Prestamo.java
│
├── Biblioteca.java
├── BibliotecaApp.java
│
└── README.md
```

### 🧩 Descripción de clases

| Archivo | Tipo | Descripción |
|----------|------|-------------|
| `DatosInvalidosException.java` | Excepción | Lanza errores por datos no válidos (ISBN, año, email, etc.). |
| `LibroNoDisponibleException.java` | Excepción | Se lanza si no hay ejemplares disponibles para préstamo. |
| `UsuarioSinCupoException.java` | Excepción | Indica que el usuario superó el límite de préstamos o multas. |
| `EstadoPrestamo.java` | Enum | Define los estados de un préstamo (`ACTIVO`, `DEVUELTO`, `VENCIDO`). |
| `Libro.java` | Clase | Modela los libros con validaciones, disponibilidad y control de préstamos. |
| `Usuario.java` | Clase | Modela a los usuarios con control de multas y préstamos. |
| `Prestamo.java` | Clase | Registra los préstamos con fechas, estado y cálculo de multas. |
| `Biblioteca.java` | Clase | Control central del sistema: gestiona usuarios, libros y préstamos. |
| `BibliotecaApp.java` | Main | Interfaz por consola con menú de opciones. |
| `README.md` | Documento | Explicación general, estructura y ejecución. |

---

## 🖥️ Menú principal (BibliotecaApp)

```
1. Agregar libro
2. Registrar usuario
3. Realizar préstamo
4. Devolver libro
5. Consultar libros disponibles
6. Consultar préstamos de usuario
7. Listar usuarios con multas
8. Top 5 libros más prestados
9. Salir
```

Cada opción ejecuta una acción específica dentro del sistema.  
Los datos se validan automáticamente y los errores se manejan con excepciones personalizadas.

---

## 🧩 Conceptos aplicados

| Concepto | Implementación |
|-----------|----------------|
| **POO (Encapsulación, Clases, Objetos)** | Clases Libro, Usuario, Prestamo, Biblioteca |
| **Tipos primitivos y Wrappers** | Uso de `int`, `Integer`, `BigDecimal` |
| **Excepciones personalizadas** | `DatosInvalidosException`, `UsuarioSinCupoException`, `LibroNoDisponibleException` |
| **Validaciones** | ISBN (13 dígitos), año, email, límites de multas y préstamos |
| **Colecciones y Streams** | `HashMap`, `ArrayList`, `Stream API` |
| **Concurrencia** | `synchronized` y `AtomicInteger` para IDs |
| **BigDecimal** | Cálculo preciso de multas monetarias |
| **Enum** | Control de estado de préstamos (`ACTIVO`, `DEVUELTO`, `VENCIDO`) |

---

## 💻 Ejecución del programa

### 🔧 Requisitos
- Java 17 o superior
- Consola o IDE (IntelliJ / Eclipse / NetBeans)

### ▶️ Compilar y ejecutar desde consola

Ubicado en la carpeta del proyecto (`biblioteca/`):

```bash
javac *.java
java BibliotecaApp
```

### 🧪 Datos de ejemplo
El programa inicia con algunos libros y usuarios precargados para pruebas:
- **Libros:**  
  - Estructuras de Datos (3 copias)  
  - Programación en Java (2 copias)  
  - Algoritmos (1 copia)
- **Usuarios:**  
  - María Pérez (maria@example.com)  
  - Juan Gómez (juan@example.com)

---

## 📊 Reportes incluidos
- **Usuarios con multas pendientes**
  > Lista de usuarios con saldo > $0.

- **Top 5 libros más prestados**
  > Ordena los libros según el contador `vecesPrestado`.

---

## 👨‍💻 Autor
**Nombre:** Sebastian Hoyos  
**Curso:** Programación Orientada a Objetos  
**Proyecto:** Parcial Final – Sistema de Gestión de Biblioteca  
**Fecha de entrega:** 9 de noviembre de 2025

---

## 🏁 Conclusión
Este proyecto demuestra el uso de la **Programación Orientada a Objetos** en un contexto práctico, integrando:
- Validaciones reales,
- Control de excepciones,
- Uso correcto de tipos de datos,
- Y aplicación de principios sólidos de diseño de software.

```
© 2025 - Sistema de Biblioteca en Java. Todos los derechos reservados.
```
