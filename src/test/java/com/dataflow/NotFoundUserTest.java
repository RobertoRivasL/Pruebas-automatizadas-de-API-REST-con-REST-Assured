package com.dataflow;

import com.dataflow.config.ApiConfig;
import com.dataflow.support.ReporteConsolaExtension;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;

/**
 * Prueba GET para un usuario inexistente en la API.
 *
 * <p><b>Propósito:</b> Verificar que la API retorna 404 Not Found para un ID no existente.</p>
 *
 * <p><b>Parámetros:</b> <code>id</code>: 999</p>
 *
 * <p><b>Ejemplo:</b></p>
 * <pre>GET /users/999</pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class NotFoundUserTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void usuarioNoEncontrado() {
        System.out.println("[OPERACIÓN] GET /users/999 - Usuario inexistente");
        System.out.println("→ Validaciones esperadas: 404 Not Found");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
        .when()
            .get("/users/999")
        .then()
            .statusCode(404);

        System.out.println("✔ Validación OK: Código 404 recibido.");
    }
}