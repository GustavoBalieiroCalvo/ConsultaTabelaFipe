package com.tabelafipe.buscafipe.main.service;

import java.util.List;
import java.util.Map;

public interface IConverteDados {
    <T> T  obterDados(String json, Class<T> classe);
    public <T> List<T> obterLista(String json, Class<T> classe);
}
