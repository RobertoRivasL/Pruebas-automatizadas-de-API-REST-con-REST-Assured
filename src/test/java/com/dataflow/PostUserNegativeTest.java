package com.dataflow;

import com.dataflow.config.ApiConfig;
import com.dataflow.support.ReporteConsolaExtension;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;

/**
 * Prueba POST negativa para enviar datos vacíos.
 *
 * <p><b>Propósito:</b> Validar el comportamiento cuando se intenta crear un usuario sin datos.
 * La API Reqres permite el POST vacío (modo demo) y retorna 201.</p>
 *
 * <p><b>Ejemplo:</b></p>
 * <pre>POST /users</pre>
 */
@ExtendWith(ReporteConsolaExtension.class)
public class PostUserNegativeTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    @Test
    public void registroUsuarioSinDatos() {
        System.out.println("[OPERACIÓN] POST /users - Registro sin body");
        System.out.println("→ Body enviado: {}");
        System.out.println("→ Validaciones esperadas: 201 (demo), se crea recurso sin validar campos");

        given()
            .header(ApiConfig.getApiKeyHeaderName(), ApiConfig.getApiKeyValue())
            .contentType(ContentType.JSON)
            .body("{}")
        .when()
            .post("/users")
        .then()
            .statusCode(201);

        System.out.println("✔ Validación OK: Código 201 con body vacío (comportamiento demo).");
    }
}