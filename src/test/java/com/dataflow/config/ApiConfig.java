package com.dataflow.config;

/**
 * Configuración centralizada para la API Reqres o Mock.
 * Permite cambiar la URL base y el API Key de forma dinámica usando variables de sistema.
 */
public class ApiConfig {

    // URL base de la API (por defecto apunta a reqres.in)
    public static final String BASE_URL = System.getProperty("api.baseUrl", "https://reqres.in/api");

    // API Key requerida por Reqres
    public static final String API_KEY = System.getProperty("api.key", "reqres-free-v1");

    /**
     * Nombre del header donde se envía el API Key.
     */
    public static String getApiKeyHeaderName() {
        return "x-api-key";
    }

    /**
     * Valor del API Key.
     */
    public static String getApiKeyValue() {
        return API_KEY;
    }
}
