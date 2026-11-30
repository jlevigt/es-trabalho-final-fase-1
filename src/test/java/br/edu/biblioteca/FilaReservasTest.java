package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    @Test
    @DisplayName("R3: Professores ficam à frente de todos os alunos, mantendo FIFO entre si")
    void professoresTemPrioridadeSobreAlunos() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("aluno1", TipoUsuario.ALUNO);
        fila.reservar("prof1", TipoUsuario.PROFESSOR);
        fila.reservar("aluno2", TipoUsuario.ALUNO);
        fila.reservar("prof2", TipoUsuario.PROFESSOR);

        assertEquals(Optional.of("prof1"), fila.proximo());
        assertEquals(Optional.of("prof2"), fila.proximo());
        assertEquals(Optional.of("aluno1"), fila.proximo());
        assertEquals(Optional.of("aluno2"), fila.proximo());
    }

    @Test
    @DisplayName("R4: Visitante não pode reservar (lança IllegalStateException)")
    void visitanteNaoPodeReservar() {
        FilaReservas fila = new FilaReservas();
        assertThrows(IllegalStateException.class, () -> fila.reservar("vis", TipoUsuario.VISITANTE));
        assertEquals(0, fila.tamanho());
    }

    @Test
    @DisplayName("R5: Usuário não pode estar duas vezes na fila (lança IllegalStateException)")
    void usuarioDuplicadoLancaExcecao() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertThrows(IllegalStateException.class, () -> fila.reservar("ana", TipoUsuario.ALUNO));
        assertThrows(IllegalStateException.class, () -> fila.reservar("ana", TipoUsuario.PROFESSOR));
        assertEquals(1, fila.tamanho());
    }

    @Test
    @DisplayName("R6: Fila comporta no máximo 5 reservas; 6ª de qualquer tipo lança IllegalStateException")
    void limiteMaximoDeCincoReservas() {
        FilaReservas fila = new FilaReservas();
        for (int i = 1; i <= 5; i++) {
            fila.reservar("u" + i, TipoUsuario.ALUNO);
        }
        assertEquals(5, fila.tamanho());
        assertThrows(IllegalStateException.class, () -> fila.reservar("u6", TipoUsuario.ALUNO));
        assertThrows(IllegalStateException.class, () -> fila.reservar("p6", TipoUsuario.PROFESSOR));

        fila.proximo();
        fila.reservar("p6", TipoUsuario.PROFESSOR);
        assertEquals(5, fila.tamanho());
    }

    @Test
    @DisplayName("R7: cancelar(usuario) remove e devolve true se presente, ou false se ausente")
    void cancelarReserva() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bruno", TipoUsuario.ALUNO);

        assertFalse(fila.cancelar("carlos"));
        assertTrue(fila.cancelar("ana"));
        assertEquals(1, fila.tamanho());
        assertFalse(fila.cancelar("ana"));

        fila.reservar("ana", TipoUsuario.ALUNO);
        assertEquals(Optional.of("bruno"), fila.proximo());
        assertEquals(Optional.of("ana"), fila.proximo());
    }

    @Test
    @DisplayName("R8: posicao(usuario) devolve posição a partir de 1, ou 0 se ausente")
    void posicaoNaFila() {
        FilaReservas fila = new FilaReservas();
        assertEquals(0, fila.posicao("ana"));

        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("prof", TipoUsuario.PROFESSOR);
        fila.reservar("bruno", TipoUsuario.ALUNO);

        assertEquals(1, fila.posicao("prof"));
        assertEquals(2, fila.posicao("ana"));
        assertEquals(3, fila.posicao("bruno"));
        assertEquals(0, fila.posicao("carlos"));
    }

    @Test
    @DisplayName("Validação: usuário nulo ou em branco, ou tipo nulo, lançam IllegalArgumentException")
    void entradasInvalidasLancamIllegalArgumentException() {
        FilaReservas fila = new FilaReservas();
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(null, TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("   ", TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("ana", null));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(null, TipoUsuario.VISITANTE));
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(null));
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(""));
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(null));
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar("  "));
    }

    @Test
    @DisplayName("R3 (cobertura): Inserção consecutiva de professores sem alunos na fila mantém ordem FIFO")
    void professoresConsecutivosSemAlunosNaFila() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("prof1", TipoUsuario.PROFESSOR);
        fila.reservar("prof2", TipoUsuario.PROFESSOR);

        assertEquals(1, fila.posicao("prof1"));
        assertEquals(2, fila.posicao("prof2"));
        assertEquals(Optional.of("prof1"), fila.proximo());
        assertEquals(Optional.of("prof2"), fila.proximo());
    }
}
