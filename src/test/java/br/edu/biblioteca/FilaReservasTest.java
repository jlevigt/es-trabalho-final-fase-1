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

    @Test
    @DisplayName("R2: proximo() remove e devolve primeiro da fila em ordem FIFO entre alunos")
    void alunosPorOrdemDeChegada() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bruno", TipoUsuario.ALUNO);

        assertEquals(2, fila.tamanho());
        assertEquals(Optional.of("ana"), fila.proximo());
        assertEquals(1, fila.tamanho());
        assertEquals(Optional.of("bruno"), fila.proximo());
        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }
}
