package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("TDD: FilaReservas")
class FilaReservasTest {

    @Test
    @DisplayName("R1: Fila nova tem tamanho 0 e proximo() devolve Optional.empty()")
    void filaNovaEstaVazia() {
        FilaReservas fila = new FilaReservas();
        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }
}
