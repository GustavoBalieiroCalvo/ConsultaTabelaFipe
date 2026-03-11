package com.tabelafipe.buscafipe.main.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Ano(
        @JsonAlias("codigo") String codigo,
        @JsonAlias("nome") String ano
) {

    @Override
    public String toString() {
        return "---> Ano: " + ano + " | Código: " + codigo ;
    }
}
