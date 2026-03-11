package com.tabelafipe.buscafipe.main.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Marca(@JsonAlias("nome") String nomeMarca,
                    @JsonAlias("codigo")int codigoMarca) {

}
