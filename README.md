# 📦 Sistema de Repartos y Logística

Un sistema completo de gestión de envíos, asignación de entregas y seguimiento de repartos en tiempo real.

---

## 🚀 Características Principales

* 📱 **Aplicación Móvil (Repartidor):** Interfaz para gestión de entregas, cambio de estados en tiempo real y mapa de ruta.
* 🖥️ **Panel Web de Administración:** Control total de usuarios, asignación de pedidos y monitoreo de repartidores.
* 📍 **Geolocalización y Mapas:** Integración con mapas para trazado y optimización de rutas de entrega.
* 🔐 **Autenticación Segura:** Sistema de roles (Administrador / Repartidor) respaldado por tokens JWT.
* 🔄 **Sincronización en Tiempo Real:** Actualizaciones instantáneas sobre el estado de cada pedido.

---

## 🛠️ Stack Tecnológico

### **Frontend / Móvil**
* **Framework:** React Native / Expo (o React para la versión web)
* **Estilos:** Tailwind CSS / StyleSheet Native
* **Iconos:** Lucide React / Ionicons

### **Backend**
* **Entorno de ejecución:** Node.js
* **Framework:** Express.js
* **Base de Datos:** PostgreSQL / MySQL (con Prisma ORM o Sequelize)
* **Autenticación:** JSON Web Tokens (JWT) & bcrypt

### **Servicios de Mapas / Apis**
* Google Maps API / Leaflet / Mapbox

---

## 💻 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

* [Node.js](https://nodejs.org/) (versión 18.x o superior)
* [Git](https://git-scm.com/)
* [PostgreSQL](https://www.postgresql.org/) o [MySQL](https://www.mysql.com/)
* [Expo Go](https://expo.dev/) (en tu dispositivo móvil si usas React Native)

---

## ⚙️ Instalación y Configuración

Sigue estos pasos para levantar el proyecto en tu entorno local:

### 1. Clonar el repositorio
```bash
git clone [https://github.com/tu-usuario/repartos-app.git](https://github.com/tu-usuario/repartos-app.git)
cd repartos-app

