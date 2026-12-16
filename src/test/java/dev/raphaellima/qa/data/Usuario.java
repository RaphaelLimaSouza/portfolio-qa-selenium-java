package dev.raphaellima.qa.data;

import com.fasterxml.jackson.annotation.JsonIgnore;

public record Usuario(String nome, String email, String password, String administrador) {
    @JsonIgnore
    public boolean isAdmin() {
        return "true".equals(administrador);
    }

    public Usuario comEmail(String novoEmail) {
        return new Usuario(nome, novoEmail, password, administrador);
    }

    public Usuario comNome(String novoNome) {
        return new Usuario(novoNome, email, password, administrador);
    }
}
