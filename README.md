# Sistema de Gestion de Usuarios y Permisos - Active Directory

<p align="center">
  <img src="https://img.shields.io/badge/Java-11-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 11"/>
  <img src="https://img.shields.io/badge/JavaFX-17.0.2-blue?style=for-the-badge&logo=java&logoColor=white" alt="JavaFX 17"/>
  <img src="https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
</p>

Aplicacion de escritorio desarrollada con **JavaFX** que simula un sistema tipo **Active Directory** para la gestion jerarquica de grupos y usuarios con control de acceso basado en roles. Implementa estructuras de datos avanzadas como **arboles AVL** y **arboles n-arios** con algoritmos recursivos.

---

## Tabla de Contenidos

- [Caracteristicas](#caracteristicas)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Requisitos Previos](#requisitos-previos)
- [Como Ejecutar](#como-ejecutar)
- [Modulos de la Aplicacion](#modulos-de-la-aplicacion)
- [Estructuras de Datos](#estructuras-de-datos)
- [Datos Iniciales](#datos-iniciales)

---

## Caracteristicas

- **Gestion de Grupos** - Crear, eliminar y visualizar grupos organizacionales en estructura jerarquica
- **Gestion de Usuarios** - Registrar, buscar y eliminar usuarios con roles (Admin, Editor, Lectura)
- **Reportes y Analisis** - Estadisticas completas calculadas recursivamente sobre toda la estructura
- **Arbol AVL** - Almacenamiento autobalanceado de usuarios con complejidad O(log n)
- **Arbol N-ario** - Estructura jerarquica ilimitada para grupos y subgrupos
- **Interfaz grafica** - UI construida programaticamente con JavaFX, organizada en pestanas

---

## Estructura del Proyecto

```
examen-javafx/
├── pom.xml
└── src/main/java/
    ├── Main/
    │   └── Main.java                # Punto de entrada de la aplicacion
    ├── GUI/
    │   ├── VistaPrincipal.java      # Ventana principal con pestanas
    │   ├── PanelGrupos.java         # Panel de gestion de grupos
    │   ├── PanelUsuarios.java       # Panel de gestion de usuarios
    │   └── PanelReportes.java       # Panel de reportes y analisis
    └── Model/
        ├── Usuario.java             # Modelo de usuario
        ├── NodoAVL.java             # Nodo del arbol AVL
        ├── ArbolAVL.java            # Arbol AVL autobalanceado
        ├── NodoGrupo.java           # Nodo del arbol de grupos
        └── ArbolGrupos.java         # Arbol n-ario de grupos
```

---

## Requisitos Previos

| Herramienta | Version |
|-------------|---------|
| **JDK**     | 11 o superior |
| **Maven**   | 3.x |

> **Nota:** Las dependencias de JavaFX se descargan automaticamente a traves de Maven. No es necesario instalar JavaFX por separado.

---

## Como Ejecutar

### Opcion 1: Ejecucion directa con Maven (recomendada)

```bash
# Clonar el repositorio
git clone https://github.com/Ronald-Vargas/examen-javafx.git
cd examen-javafx

# Compilar y ejecutar
mvn clean javafx:run
```

### Opcion 2: Generar JAR ejecutable

```bash
# Empaquetar la aplicacion
mvn clean package

# Ejecutar el JAR generado
java -jar target/ExamenFinalEstructuras-1.0-SNAPSHOT.jar
```

### Opcion 3: Desde un IDE (IntelliJ IDEA / Eclipse)

1. Importar el proyecto como **proyecto Maven**
2. Configurar el SDK a **Java 11** o superior
3. Ejecutar la clase `Main.Main`

---

## Modulos de la Aplicacion

### 1. Gestion de Grupos

- Crear nuevos grupos bajo un grupo padre
- Eliminar grupos junto con todos sus subgrupos
- Visualizar la jerarquia completa de la organizacion
- Contador de usuarios por grupo

### 2. Gestion de Usuarios

- Registrar usuarios asignandolos a un grupo especifico
- Busqueda global recursiva por username en toda la estructura
- Eliminar usuarios del arbol AVL correspondiente
- Listado ordenado de usuarios por grupo (recorrido inorden)
- Deteccion de usernames duplicados

### 3. Reportes y Analisis

- Total de grupos y usuarios en el sistema
- Grupo con mayor cantidad de usuarios
- Distribucion de roles (Admin / Editor / Lectura)
- Estadisticas de usernames y alturas de arboles AVL
- Visualizacion completa de la estructura jerarquica

---

## Estructuras de Datos

### Arbol AVL

Arbol binario de busqueda autobalanceado utilizado para almacenar usuarios dentro de cada grupo. Mantiene el orden alfabetico por `username` y garantiza operaciones en **O(log n)**.

- Rotaciones simples y dobles para mantener el balance
- Insercion, eliminacion y busqueda balanceadas
- Recorrido inorden para listado ordenado

### Arbol N-ario

Arbol de multiples hijos utilizado para representar la jerarquia organizacional. Cada nodo puede tener una cantidad ilimitada de subgrupos.

- Nodo raiz: **Empresa**
- Recorridos recursivos para busqueda, conteo y reportes

---

## Datos Iniciales

La aplicacion se inicializa con una estructura predefinida:

```
Empresa
├── TI
│   ├── Desarrollo (Carlos, Maria, Pedro)
│   └── Soporte (Luis, Carmen)
├── RRHH (Laura, Diego, Sofia)
├── Ventas (Roberto, Elena, Miguel, Patricia)
├── Marketing (Andrea, Jorge, Valeria)
└── Finanzas (Ricardo, Gabriela, Fernando)
```

**20 usuarios** distribuidos en **7 grupos** con roles variados (Admin, Editor, Lectura).

---

## Tecnologias

- **Java 11** - Lenguaje de programacion
- **JavaFX 17.0.2** - Framework para la interfaz grafica
- **Maven** - Gestion de dependencias y build
- **maven-shade-plugin** - Empaquetado en JAR ejecutable
