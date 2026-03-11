package com.tabelafipe.buscafipe.main.model;

import java.util.List;

public record ModelosResponse(
        List<ModeloTransicao> modelos,
        List<Ano> anos) {
}
