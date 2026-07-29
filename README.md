# 📦 Proyecto Repartos

Sistema de gestión de entregas y repartos desarrollado en Java aplicándole principios de Programación Orientada a Objetos (POO) con persistencia de datos en MySQL.

---

## 🚀 Descripción del Proyecto

Este proyecto implementa la lógica de un sistema de repartos y logística aplicando los principios fundamentales de la **Programación Orientada a Objetos (POO)**. Permite administrar los pedidos, clientes, repartidores y el estado de los envíos de forma estructurada y persistente a través de una base de datos **MySQL**.

---

## 🧩 Conceptos de POO Aplicados

* **Encapsulamiento:** Protección de los atributos de las clases (Pedidos, Repartidor, Cliente) mediante getters y setters.
* **Herencia:** Jerarquía entre tipos de usuarios o tipos de entregas (ej. *Entrega Express*, *Entrega Estándar*).
* **Polimorfismo:** Implementación de comportamientos dinámicos según el tipo de reparto o usuario.
* **Abstracción:** Modelado de entidades del mundo real (Entregas, Vehículos, Rutas) dentro de clases Java.

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje de Programación:** Java (JDK 11 o superior)
* **Base de Datos:** MySQL
* **Conector BD:** JDBC (Java Database Connectivity / MySQL Connector)
* **IDE Recomendado:** NetBeans / IntelliJ IDEA / Eclipse

---

## 💻 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **Java Development Kit (JDK):** Versión 11 o superior.
2. **Servidor MySQL:** A través de XAMPP, WAMP o MySQL Server.
3. **IDE de Java:** NetBeans, IntelliJ IDEA o Eclipse.

---

## 📁 Estructura del Proyecto

```text
ProyectoFinal2/
├── .idea/
└── src/main/java/udla/jcomina/
    ├── Interfaces/
    │   ├── Asignable.java
    │   └── Persistible.java
    ├── Persistencia/
    │   ├── ClienteDAO.java
    │   ├── ConexionMysql.java
    │   ├── PedidoDAO.java
    │   └── RepartidorDAO.java
    ├── Servicio/
    │   ├── GestionAsignacionPedidos.java
    │   ├── GestorPedidos.java
    │   ├── GestorUsuario.java
    │   └── SistemaReparto.java
    ├── UI/
    │   └── main.java
    └── model/
        ├── Cliente.java
        ├── Pedido.java
        ├── Persona.java
        ├── Repartidor.java
        ├── TipoVehiculo.java
        ├── Zona.java
        ├── estadoPedido.java
        ├── estadoRepartidor.java
        └── prioridad.java
├── .gitignore
├── pom.xml
└── README.md
