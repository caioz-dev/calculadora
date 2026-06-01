package com.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    // --- somar ---

    @Test
    void somar_numerosPositivos() {
        assertEquals(7.0, calc.somar(3, 4));
    }

    @Test
    void somar_numerosNegativos() {
        assertEquals(-5.0, calc.somar(-2, -3));
    }

    @Test
    void somar_comZero() {
        assertEquals(10.0, calc.somar(10, 0));
    }

    @Test
    void somar_positivoComNegativo() {
        assertEquals(1.0, calc.somar(4, -3));
    }

    // --- subtrair ---

    @Test
    void subtrair_numerosPositivos() {
        assertEquals(3.0, calc.subtrair(7, 4));
    }

    @Test
    void subtrair_numerosNegativos() {
        assertEquals(-1.0, calc.subtrair(-3, -2));
    }

    @Test
    void subtrair_comZero() {
        assertEquals(5.0, calc.subtrair(5, 0));
    }

    @Test
    void subtrair_resultadoNegativo() {
        assertEquals(-2.0, calc.subtrair(3, 5));
    }

    // --- multiplicar ---

    @Test
    void multiplicar_numerosPositivos() {
        assertEquals(12.0, calc.multiplicar(3, 4));
    }

    @Test
    void multiplicar_numerosNegativos() {
        assertEquals(6.0, calc.multiplicar(-2, -3));
    }

    @Test
    void multiplicar_porZero() {
        assertEquals(0.0, calc.multiplicar(99, 0));
    }

    @Test
    void multiplicar_positivoPorNegativo() {
        assertEquals(-8.0, calc.multiplicar(4, -2));
    }

    // --- dividir ---

    @Test
    void dividir_numerosPositivos() {
        assertEquals(3.0, calc.dividir(9, 3));
    }

    @Test
    void dividir_numerosNegativos() {
        assertEquals(2.0, calc.dividir(-6, -3));
    }

    @Test
    void dividir_zeroPorNumero() {
        assertEquals(0.0, calc.dividir(0, 5));
    }

    @Test
    void dividir_resultadoDecimal() {
        assertEquals(2.5, calc.dividir(5, 2));
    }

    @Test
    void dividir_porZeroLancaExcecao() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calc.dividir(10, 0)
        );
        assertEquals("Divisor não pode ser zero.", ex.getMessage());
    }
}
