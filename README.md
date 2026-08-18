![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Formativa 1 – Desarrollo Orientado a Objetos II

## 👤 Autor del proyecto
- **Nombre:** Constanza Alejandra Tamayo Pozo
- **Carrera:** Analista Programador Computacional
- **Asignatura:** Desarrollo Orientado a Objetos II
- **Sección:** 003A
- **Sede:** Duoc UC Online

---

## 📘 Descripción general del sistema
SpeedFastApp es una aplicación en Java que gestiona la asignación de repartidores para pedidos de comida, encomiendas y pedidos express, aplicando conceptos de Programación Orientada a Objetos como herencia, polimorfismo, sobreescritura y sobrecarga de métodos.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 SpeedFastApp/
├── 📁 src/
│   └── main/
│       ├── java/
│       │   └── cl/
│       │       └── speedfast/
│       │           ├── app/              
│       │           │   └── Main.java
│       │           │
│       │           └── model/          
│       │               ├── Pedido.java
│       │               ├── PedidoComida.java
│       │               ├── PedidoEncomienda.java
│       │               └── PedidoExpress.java
│       │
│       └── resources/                  
│
├── .gitignore
└── pom.xml                        

```

## 🔹 Conceptos aplicados

- **Encapsulamiento:** atributos privados en la clase `Pedido`.
- **Herencia:** las clases `PedidoComida`, `PedidoEncomienda` y `PedidoExpress` heredan de `Pedido`.
- **Sobrescritura:** cada tipo de pedido redefine el método `asignarRepartidor()`.
- **Sobrecarga:** se utiliza una versión de `asignarRepartidor()` que recibe el nombre del repartidor.
- **Polimorfismo:** objetos de las clases derivadas son tratados como objetos de tipo `Pedido`.

---

## ▶️ Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase `Main`.
3. Visualizar en consola la asignación de repartidores para cada tipo de pedido.

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa 1
