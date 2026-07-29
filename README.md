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
repartos/
├── src/
│   ├── config/          # Clase de conexión a la Base de Datos (JDBC)
│   ├── model/           # Clases POO (Cliente, Repartidor, Pedido, Vehiculo)
│   ├── dao/             # Data Access Object (Consultas SQL, Altas, Bajas, Cambios)
│   ├── controller/      # Lógica de negocio
│   └── view/            # Interfaz de usuario (Consola o Swing/JavaFX)
├── lib/                 # Librerías (Driver JDBC mysql-connector-j.jar)
├── database.sql         # Script para la creación de la Base de Datos
└── README.md            # Documentación del proyecto
1. Abre tu administrador de MySQL (phpMyAdmin / MySQL Workbench).
2. Crea la base de datos para el proyecto:
   ```sql
   CREATE DATABASE repartos_db
