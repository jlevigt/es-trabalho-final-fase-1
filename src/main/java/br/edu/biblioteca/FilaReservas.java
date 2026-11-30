package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private record Reserva(String usuario, TipoUsuario tipo) {}

    private final List<Reserva> fila = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("visitante não pode reservar");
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

    public Optional<String> proximo() {
        if (fila.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fila.remove(0).usuario());
    }
}
