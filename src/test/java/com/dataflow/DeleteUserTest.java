package com.dataflow;

import com.dataflow.config.ApiConfig;
import com.dataflow.support.ReporteConsolaExtension;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;

/**
 * Prueba DELETE para eliminar un usuario existente.
 *
 * <p><b>Propósito:</b> Validar que la API permita eliminar un usuario y devuelva 204.</p>
 *
 * <p><b>Parámetros:</b> <code>id</code>: 2</p>
 *
 * <p><b>Ejemplo:</b></p>
 * <pre>DELETE /users/2</pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class DeleteUserTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void eliminarUsuario() {
        System.out.println("[OPERACIÓN] DELETE /users/2 - Eliminación de usuario");
        System.out.println("→ Validaciones esperadas: 204 sin contenido");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
        .when()
            .delete("/users/2")
        .then()
            .statusCode(204);

        System.out.println("✔ Validación OK: Código 204 sin contenido.");
    }
}