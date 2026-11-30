package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private final List<String> fila = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        fila.add(usuario);
    }

    public int tamanho() {
        return fila.size();
    }

    public Optional<String> proximo() {
        if (fila.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fila.remove(0));
    }
}
