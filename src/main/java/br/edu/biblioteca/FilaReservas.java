package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Fila de reservas com prioridade para professores e limite máximo de 5 reservas.
 */
public class FilaReservas {

    private static final int CAPACIDADE_MAXIMA = 5;

    private record Reserva(String usuario, TipoUsuario tipo) {}

    private final List<Reserva> fila = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        exigirUsuario(usuario);
        if (tipo == null) {
            throw new IllegalArgumentException("tipo de usuário obrigatório");
        }
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("visitante não pode reservar");
        }
        if (fila.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("fila de reservas cheia");
        }
        if (indiceDe(usuario) >= 0) {
            throw new IllegalStateException("usuário já está na fila");
        }

        if (tipo == TipoUsuario.PROFESSOR) {
            int pos = 0;
            while (pos < fila.size() && fila.get(pos).tipo() == TipoUsuario.PROFESSOR) {
                pos++;
            }
            fila.add(pos, new Reserva(usuario, tipo));
        } else {
            fila.add(new Reserva(usuario, tipo));
        }
    }

    public int tamanho() {
        return fila.size();
    }

    public int posicao(String usuario) {
        exigirUsuario(usuario);
        return indiceDe(usuario) + 1;
    }

    public boolean cancelar(String usuario) {
        exigirUsuario(usuario);
        int idx = indiceDe(usuario);
        if (idx < 0) {
            return false;
        }
        fila.remove(idx);
        return true;
    }

    public Optional<String> proximo() {
        if (fila.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fila.remove(0).usuario());
    }

    private void exigirUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("usuário obrigatório");
        }
    }

    private int indiceDe(String usuario) {
        for (int i = 0; i < fila.size(); i++) {
            if (fila.get(i).usuario().equals(usuario)) {
                return i;
            }
        }
        return -1;
    }
}
