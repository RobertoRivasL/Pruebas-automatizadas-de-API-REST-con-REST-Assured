package com.dataflow;

import com.dataflow.config.ApiConfig;
import com.dataflow.support.ReporteConsolaExtension;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Prueba POST para registrar un nuevo usuario en la API Reqres.
 *
 * <p><b>Propósito:</b> Validar que la API permita crear un usuario y devuelva
 * un ID junto con los datos enviados.</p>
 *
 * <p><b>Parámetros:</b></p>
 * <ul>
 *     <li><code>name</code>: "Roberto" - nombre del usuario.</li>
 *     <li><code>job</code>: "QA Automation" - cargo del usuario.</li>
 * </ul>
 *
 * <p><b>Ejemplo de petición:</b></p>
 * <pre>POST /users</pre>
 *
 * <p><b>Resultado esperado:</b></p>
 * <pre>
 * Status: 201 Created
 * name = "Roberto"
 * job = "QA Automation"
 * id != null
 * </pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class PostUserTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void registroUsuarioExitoso() {
        String requestBody = "{\"name\":\"Roberto\",\"job\":\"QA Automation\"}";
        System.out.println("[OPERACIÓN] POST /users - Registro de nuevo usuario");
        System.out.println("→ Body enviado: " + requestBody);
        System.out.println("→ Validaciones esperadas: 201, name, job, id");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Roberto"))
            .body("job", equalTo("QA Automation"))
            .body("id", notNullValue());

        System.out.println("✔ Validación OK: Código 201, campos y ID presentes.");
    }
}