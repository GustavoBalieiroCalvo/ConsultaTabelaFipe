package com.tabelafipe.buscafipe.main.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModeloTransicao(
        @JsonAlias("nome")String nomeModelo,
        @JsonAlias("codigo") int codigoModelo) {

    @Override
    public String toString() {
        return "---> Nome: " + nomeModelo + " | " + "Código: " + codigoModelo;
    }
}
