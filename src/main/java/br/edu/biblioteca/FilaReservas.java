package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE_MAXIMA = 5;

    private record Reserva(String usuario, TipoUsuario tipo) {}

    private final List<Reserva> fila = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("usuário obrigatório");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("tipo de usuário obrigatório");
        }
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("visitante não pode reservar");
        }
        if (fila.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("fila de reservas cheia");
        }
        if (fila.stream().anyMatch(r -> r.usuario().equals(usuario))) {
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
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("usuário obrigatório");
        }
        for (int i = 0; i < fila.size(); i++) {
            if (fila.get(i).usuario().equals(usuario)) {
                return i + 1;
            }
        }
        return 0;
    }

    public boolean cancelar(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("usuário obrigatório");
        }
        return fila.removeIf(r -> r.usuario().equals(usuario));
    }

    public Optional<String> proximo() {
        if (fila.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fila.remove(0).usuario());
    }
}
