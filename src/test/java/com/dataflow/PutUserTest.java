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
 * Prueba PUT para actualizar los datos de un usuario existente.
 *
 * <p><b>Propósito:</b> Validar que la API permita actualizar el nombre y cargo.</p>
 *
 * <p><b>Parámetros:</b></p>
 * <ul>
 *     <li><code>id</code>: 2</li>
 *     <li><code>name</code>: "Roberto"</li>
 *     <li><code>job</code>: "QA Lead"</li>
 * </ul>
 *
 * <p><b>Ejemplo:</b></p>
 * <pre>PUT /users/2</pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class PutUserTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void actualizarUsuario() {
        String requestBody = "{\"name\":\"Roberto\",\"job\":\"QA Lead\"}";
        System.out.println("[OPERACIÓN] PUT /users/2 - Actualización de usuario");
        System.out.println("→ Body enviado: " + requestBody);
        System.out.println("→ Validaciones esperadas: 200, name y job actualizados");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .put("/users/2")
        .then()
            .statusCode(200)
            .body("name", equalTo("Roberto"))
            .body("job", equalTo("QA Lead"));

        System.out.println("✔ Validación OK: Código 200, datos actualizados.");
    }
}