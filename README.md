# 🧪 Pruebas Automatizadas de API REST con REST Assured y API Key

Este proyecto implementa una suite de **pruebas automatizadas** sobre la API pública [Reqres](https://reqres.in), validando sus endpoints principales con **Java, JUnit 5 y REST Assured**.
Incluye autenticación mediante **header `x-api-key`** y **perfiles Maven** para ejecución simplificada.

---

## 📌 Objetivos del Proyecto
- Validar el comportamiento esperado de los principales endpoints REST.
- Asegurar códigos de estado, cuerpo de respuesta, headers y tiempos de respuesta.
- Detectar comportamientos inesperados o falta de validaciones.
---

![Ejecución de pruebas RESTAssured](attachment:image)

## 📂 Estructura del Proyecto
```
libreria-restassured-apikey/
├── pom.xml
├── README.md
├── src/test/java/com/dataflow/config/ApiConfig.java
├── src/test/java/com/dataflow/support/ReporteConsolaExtension.java
├── src/test/java/com/dataflow/GetUserTest.java
├── src/test/java/com/dataflow/PostUserTest.java
├── src/test/java/com/dataflow/PutUserTest.java
├── src/test/java/com/dataflow/DeleteUserTest.java
├── src/test/java/com/dataflow/NotFoundUserTest.java
└── src/test/java/com/dataflow/PostUserNegativeTest.java
```

---

## 🛠 Herramientas Utilizadas
- **Java 17** – Lenguaje base.
- **Maven** – Gestión de dependencias y perfiles de ejecución.
- **JUnit 5** – Framework de testing.
- **REST Assured** – Peticiones HTTP y validaciones.
- **Hamcrest** – Matchers expresivos.
- **ReporteConsolaExtension** – Extensión JUnit para logs uniformes en consola.

---

## 🔗 Endpoints Probados
1. **GET /users/{id}** – Verificación de existencia de usuario.
2. **POST /users** – Registro exitoso de usuario nuevo.
3. **PUT /users/{id}** – Modificación de datos de un usuario.
4. **DELETE /users/{id}** – Eliminación de un usuario.
5. **GET /users/{id} (inexistente)** – Validación de 404.
6. **POST /users** (sin body) – Caso negativo.

---

## 📜 Código Java Funcional
- Tests con **JavaDoc** (propósito, parámetros, ejemplos).
- Configuración centralizada en `ApiConfig` (BASE_URL + API_KEY).
- Reporte detallado en consola con `ReporteConsolaExtension`.

---

## ▶ Ejecución

### 🔹 Usando perfiles Maven
**API real (Reqres con API Key):**
```bash
mvn test -Preal
```

**Mock local:**
```bash
mvn test -Pmock
```

### Reporte HTML
Generar reporte HTML local:
```bash
mvn test -Pci
mvn surefire-report:report -Pci
# HTML: target/site/surefire-report.html
```

> Los perfiles Maven definen las propiedades `<api.baseUrl>` y `<api.key>`, que son inyectadas
> al runtime de pruebas mediante `maven-surefire-plugin` (`systemPropertyVariables`). `ApiConfig`
> las lee con `System.getProperty(...)`.

---

## 📊 Ejemplo de Log (con ReporteConsolaExtension)
```
────────────────────────────────────────────────────────
⏱  INICIO TEST: registroUsuarioExitoso()
📘 Clase: PostUserTest  |  🔧 Método: registroUsuarioExitoso
🗓  Inicio: 2025-08-15T23:20:00Z
🌐 BASE_URL: https://reqres.in/api
🔑 API KEY (presente): true
────────────────────────────────────────────────────────
[OPERACIÓN] POST /users - Registro de nuevo usuario
→ Body enviado: {"name":"Roberto","job":"QA Automation"}
→ Validaciones esperadas: 201, name, job, id
✔ Validación OK: Código 201, campos y ID presentes.
✅ ESTADO: EXITOSO
🕒 Duración: 534 ms
🗓  Fin: 2025-08-15T23:20:00Z
────────────────────────────────────────────────────────
```

---

## 📈 Hallazgos Técnicos
- `POST /users` permite cuerpos vacíos y retorna `201` (modo demo) → evidencia de falta de validación en endpoint de ejemplo.
- Tiempos de respuesta generalmente **< 1s**.
- Endpoints de escritura requieren **`x-api-key`** para evitar `401 Unauthorized`.

---

## 📷 Capturas / Logs
Incluye logs de consola como el anterior y/o imágenes de ejecución en IntelliJ/VSCode.


### 🔹 Perfil CI/CD
Ejecuta las pruebas en modo CI/CD, generando reportes XML y HTML:

```bash
mvn test -Pci
```

Los reportes estarán en:
- `target/surefire-reports/`
- `target/surefire-reports-html/`


### 🔹 Perfil CI/CD
Ejecuta las pruebas en modo CI/CD, generando reportes XML y HTML:

```bash
mvn test -Pci
```

Los reportes estarán en:
- `target/surefire-reports/`
- `target/surefire-reports-html/`


### 🔹 Integración Continua con Jenkins

Se incluye un **Jenkinsfile** para ejecutar los tests en pipeline CI/CD.

1. Configura en Jenkins:
   - JDK 17 (`JDK17`)
   - Maven 3 (`M3`)
2. Define credenciales o variables si deseas sobreescribir `API_BASE_URL` y `API_KEY`.
3. Ejecuta el pipeline:
   - Descargará el código.
   - Compilará y ejecutará con `mvn test -Pci`.
   - Generará reportes XML y HTML.

Los resultados estarán disponibles en:
- **JUnit reports:** `target/surefire-reports/` (leídos por Jenkins automáticamente).
- **Reporte HTML:** `target/surefire-reports-html/index.html` (publicado en Jenkins).
