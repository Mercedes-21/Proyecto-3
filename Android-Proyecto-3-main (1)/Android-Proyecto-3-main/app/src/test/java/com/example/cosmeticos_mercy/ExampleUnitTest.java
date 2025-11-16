package com.example.cosmeticos_mercy;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test unitario de ejemplo para el proyecto
 *
 * Ver documentación: http://d.android.com/tools/testing
 */
public class ExampleUnitTest {

    @Test
    public void suma_isCorrect() {
        int resultado = 2 + 2;
        assertEquals(4, resultado);
    }

    @Test
    public void comparar_strings() {
        String texto = "Hola Android";
        assertTrue(texto.contains("Android"));
    }

    @Test
    public void verificar_saludo() {
        String nombre = "Mercy";
        String saludo = "¡Hola " + nombre + "!";
        assertEquals("¡Hola Mercy!", saludo);
    }
}

