# 🧠 Nexus Guard: Decision Engine API

Este proyecto es una API REST desarrollada para mi clase de **Desarrollo Web en IDAT**. Mi objetivo fue crear un **Motor de Decisiones** que evalúa si un usuario califica para un beneficio (como un crédito o acceso VIP) sin necesidad de reprogramar el software cada vez que una regla cambia.

---

## 💼 El Problema que encontré
Normalmente, las reglas de negocio (ej: "sueldo > 5000") se escriben directamente en el código (**hardcoded**). Si el banco decide cambiar ese monto, el programador debe modificar el código, compilar y volver a desplegar todo. Esto es lento, genera riesgos y quita agilidad al negocio.

## 🛠️ Mi Solución: Externalizar la Lógica
Diseñé una API que separa la lógica de la aplicación de las reglas de negocio:
1. El cliente envía los datos del usuario en un **JSON**.
2. Mi API busca la regla activa en la base de datos **H2**.
3. El motor compara los datos y responde si el acceso es **Concedido** o **Denegado**.

De esta forma, si el negocio quiere cambiar una condición, solo se actualiza un dato en la DB y todas las aplicaciones conectadas reciben la nueva lógica al instante.

---

## 🎯 ¿Por qué un "Motor" y no solo código?
Para este proyecto decidí no usar lógica fija en la capa de Servicio porque:
* **Evito Re-despliegues**: No tengo que subir una nueva versión del código solo para cambiar un número.
* **Escalabilidad**: Si mañana hay 10 microservicios que necesitan la misma regla, todos consultan a **Nexus Guard** en lugar de tener la lógica repetida.
* **Dato vs Código**: Aprendí que es más eficiente tratar las reglas como "datos" que el software procesa. 
---

## 🏗️ Arquitectura y Tecnologías
* **Java 21 & Spring Boot 3.5.10**: Backend y gestión de lógica.
* **Spring Data JPA & H2 Database**: Base de datos en memoria para portabilidad.
* **Spring Security**: Seguridad básica (**Basic Auth**) para proteger los endpoints.
* **SpringDoc OpenAPI (Swagger)**: Documentación interactiva del contrato.

---

## 🚀 Acceso y Pruebas
### Credenciales de Seguridad:
* **Usuario:** `user`
* **Password:** `password`

### Endpoints Principales:
* **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
* **H2 Console:** `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:nexusdb`)

---

## 🎓 ¿Qué aprendí con este proyecto?
* **Desacoplamiento**: Logré que las reglas de negocio sean independientes del código fuente.
* **Manejo de Errores**: Uso de Status Codes . 