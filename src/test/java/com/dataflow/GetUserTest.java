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
 * Prueba GET para verificar que un usuario existente se obtiene correctamente.
 *
 * <p><b>Propósito:</b> Validar que la API devuelve el usuario con ID=2,
 * con código 200, cuerpo en JSON y campos clave correctos.</p>
 *
 * <p><b>Parámetros:</b></p>
 * <ul>
 *     <li><code>id</code>: 2</li>
 * </ul>
 *
 * <p><b>Ejemplo de petición:</b></p>
 * <pre>GET /users/2</pre>
 *
 * <p><b>Resultado esperado:</b></p>
 * <pre>
 * Status: 200
 * data.id = 2
 * data.email contiene "@reqres.in"
 * </pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class GetUserTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void verificarUsuarioExistente() {
        System.out.println("[OPERACIÓN] GET /users/2");
        System.out.println("→ Validaciones esperadas: status 200, JSON, id=2, email con @reqres.in");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
        .when()
            .get("/users/2")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("data.id", equalTo(2))
            .body("data.email", containsString("@reqres.in"));

        System.out.println("✔ Validaciones superadas: contenido y cabeceras OK.");
    }
}