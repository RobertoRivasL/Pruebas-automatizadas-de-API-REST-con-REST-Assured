package com.dataflow.support;

import com.dataflow.config.ApiConfig;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ExtensionContext.Namespace; // ✅ IMPORT CLAVE
import org.junit.jupiter.api.extension.TestWatcher;

import java.time.Duration;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * ReporteConsolaExtension
 *
 * Extensión JUnit 5 para imprimir un reporte uniforme y detallado en consola
 * antes y después de cada test. Registra inicio, fin, estado, duración y
 * detalles del entorno (BASE_URL, presencia de API KEY, etc.).
 */
public class ReporteConsolaExtension implements BeforeEachCallback, AfterEachCallback, TestWatcher {

    private static final Namespace NS = Namespace.create(ReporteConsolaExtension.class);
    private static final String START_KEY = "start";
    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_INSTANT;

    @Override
    public void beforeEach(ExtensionContext context) {
        ExtensionContext.Store store = context.getStore(NS);        // 👈 sin 'var'
        Instant start = Instant.now();
        store.put(START_KEY, start);

        String displayName = context.getDisplayName();
        String className = context.getRequiredTestClass().getSimpleName();
        String methodName = context.getRequiredTestMethod().getName();

        System.out.println("\n────────────────────────────────────────────────────────");
        System.out.println("⏱  INICIO TEST: " + displayName);
        System.out.println("📘 Clase: " + className + "  |  🔧 Método: " + methodName);
        System.out.println("🗓  Inicio: " + ISO.format(start));
        System.out.println("🌐 BASE_URL: " + ApiConfig.BASE_URL);
        System.out.println("🔑 API KEY (presente): " + (!ApiConfig.getApiKeyValue().isEmpty()));
        System.out.println("────────────────────────────────────────────────────────");
    }

    @Override
    public void afterEach(ExtensionContext context) {
        ExtensionContext.Store store = context.getStore(NS);        // 👈 sin 'var'
        Instant start = store.get(START_KEY, Instant.class);
        Instant end = Instant.now();
        long millis = Duration.between(start, end).toMillis();
        System.out.println("🕒 Duración: " + millis + " ms");
        System.out.println("🗓  Fin: " + ISO.format(end));
        System.out.println("────────────────────────────────────────────────────────\n");
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        System.out.println("✅ ESTADO: EXITOSO");
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        System.out.println("❌ ESTADO: FALLÓ");
        System.out.println("   Motivo: " + cause.getClass().getSimpleName() + " - " + cause.getMessage());
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        System.out.println("⚠️  ESTADO: ABORTADO");
        System.out.println("   Motivo: " + (cause != null ? cause.getMessage() : "(sin detalle)"));
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        System.out.println("⏸  ESTADO: DESHABILITADO");
        System.out.println("   Motivo: " + reason.orElse("(sin detalle)"));
    }
}
