package com.tabelafipe.buscafipe.main.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties (ignoreUnknown = true)
public record VeiculoTransicao(
        @JsonAlias("Modelo") String modelo,
        @JsonAlias("Marca") String marca,
        @JsonAlias("Valor") String valor,
        @JsonAlias("AnoModelo") int anoModelo,
        @JsonAlias("Combustivel") String combustivel,
        @JsonAlias("CodigoFipe") String codigoFipe,
        @JsonAlias("SiglaCombustivel") char siglaCombustivel
) {
}
