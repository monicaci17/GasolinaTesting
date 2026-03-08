package com.mexiti.costogasolina

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class calcularMontoTest {

    @Test
    fun calcularMonto_40l_25_53(){
        val precio = 25.53
        val cantLitros = 40.0
        val darPropina = false
        val propina = 0.0

        val montoEsperado = NumberFormat.getCurrencyInstance().format(1021.2)
        val montoActual = calcularMonto(precio, cantLitros, darPropina = darPropina, propina=propina)

        assertEquals(montoEsperado, montoActual)
    }
}