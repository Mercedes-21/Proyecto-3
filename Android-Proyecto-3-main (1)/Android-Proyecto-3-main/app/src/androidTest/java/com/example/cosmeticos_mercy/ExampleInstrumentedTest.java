package com.example.cosmeticos_mercy;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Test instrumentado que se ejecutará en un dispositivo Android
 *
 * Ver documentación: http://d.android.com/tools/testing
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Test
    public void useAppContext() {
        // Contexto de la aplicación bajo prueba
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.cosmeticos_mercy", appContext.getPackageName());
    }
}

