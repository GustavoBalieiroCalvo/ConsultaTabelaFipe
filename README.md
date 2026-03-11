# 🚗 BuscaFIPE - Consultor de Veículos (CLI)

O **BuscaFIPE** é uma aplicação Java de linha de comando desenvolvida para facilitar a consulta de preços médios de veículos (carros, motos e caminhões) no mercado brasileiro, utilizando os dados atualizados da Tabela FIPE via API REST.

---

## 🚀 Sobre o Projeto

Este projeto foi construído durante o curso de Java da Alura, focando em aplicar conceitos avançados de Programação Orientada a Objetos, consumo de serviços web e manipulação de dados com Streams.

A aplicação guia o usuário através de um fluxo interativo:
1. Seleção do tipo de veículo.
2. Filtragem de marcas disponíveis.
3. Escolha do modelo específico.
4. Consulta de valores baseada no ano/combustível.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+**: Uso intensivo de *Records*, *Switch Expressions* e *Optional*.
* **Spring Boot**: Base da aplicação para gerenciamento de dependências e execução.
* **Jackson (FasterXML)**: Biblioteca para desserialização e mapeamento de JSON para objetos Java.
* **Java Streams API**: Utilizada para filtragem eficiente e manipulação de coleções.
* **Maven**: Gerenciamento de pacotes e build do projeto.



---

## 🏗️ Arquitetura e Padrões

O projeto segue princípios de **Clean Code** e **SOLID**, dividindo as responsabilidades em camadas claras:

* **Service**: 
    * `ConsumoDados`: Responsável pela comunicação HTTP e busca do JSON bruto.
    * `ConverteDados`: Classe genérica que utiliza Jackson para transformar strings JSON em instâncias de classes/records.
* **Model**: Representação dos dados da FIPE utilizando *Records* para garantir imutabilidade.
* **Main**: Orquestração do fluxo da aplicação e interação com o usuário através do console.



---

**2025-Fevereiro**
