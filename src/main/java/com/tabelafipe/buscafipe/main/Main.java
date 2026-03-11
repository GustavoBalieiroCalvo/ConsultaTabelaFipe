package com.tabelafipe.buscafipe.main;

import com.tabelafipe.buscafipe.main.model.*;
import com.tabelafipe.buscafipe.main.service.ConsumoDados;
import com.tabelafipe.buscafipe.main.service.ConverteDados;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private final Scanner sc = new Scanner(System.in);
    private final ConsumoDados consumoDados = new ConsumoDados();
    private final ConverteDados converteDados = new ConverteDados();

    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";

    public void exibeMenu() {
        int opcao = 0;
        String tipoVeiculo = "";
        while (true) {

            System.out.println("""
                    Vamos buscar o veículo!
                    Digíte o número correspondente ao tipo de veículo que deseja buscar:
                    1-Carro
                    2-Moto
                    3-Caminhão""");

            try {
                opcao = sc.nextInt();
                sc.nextLine();

                if (opcao == 0) break;

                switch (opcao) {
                    case 1 -> tipoVeiculo = "carros";
                    case 2 -> tipoVeiculo = "motos";
                    case 3 -> tipoVeiculo = "caminhoes";
                    default -> {
                        System.out.println("Valor inválido");
                        continue;
                    }
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("O valor de entrada deve ser um número!");
                sc.nextLine();
            }
        }


        try {
            String marcasJson = consumoDados.obterDados(ENDERECO + tipoVeiculo + "/marcas/");
            //            System.out.println(marcas);



            List<Marca> listaMarcas = converteDados.obterLista(marcasJson, Marca.class);

            listaMarcas.forEach(o -> System.out.println(o.nomeMarca()));

            System.out.print("Digite o nome da marca para buscarmos os veículos correspondentes: ");
            String nomeMarcaParaBusca = sc.nextLine().toUpperCase();

            Optional<Marca> marcaParaBusca = listaMarcas.stream()
                    .filter(n -> n.nomeMarca().toUpperCase().contains(nomeMarcaParaBusca))
                    .peek(System.out::println)
                    .findFirst();


            if (marcaParaBusca.isEmpty()) {
                System.out.println("Marca não encontrada!");
                return;
            }


            int codigoMarcaParaBusca = marcaParaBusca.get().codigoMarca();
            String veiculosBuscados = consumoDados.obterDados(ENDERECO + tipoVeiculo + "/marcas/" + codigoMarcaParaBusca + "/modelos/");
            System.out.println(veiculosBuscados);

            if (veiculosBuscados.contains("error")){
                System.out.println("Modelo não encontrado na tabela FIPE");
                return;
            }

            ModelosResponse resposta = converteDados.obterDados(veiculosBuscados, ModelosResponse.class);
            resposta.modelos().forEach(System.out::println);

            System.out.print("Escolha um modelo pelo código para anos disponíveis desse modelo: ");

            int codigoModelo = sc.nextInt();
            sc.nextLine();

            String modelosBuscado = consumoDados.obterDados(ENDERECO +
                    tipoVeiculo +
                    "/marcas/" +
                    codigoMarcaParaBusca +
                    "/modelos/" +
                    codigoModelo +
                    "/anos/");

            List<Ano> anosDoModelo = converteDados.obterLista(modelosBuscado, Ano.class);

            anosDoModelo.forEach(System.out::println);

            System.out.print("Escolha um ano pelo código: ");


            String veiculoBuscado = sc.nextLine();

            String enderecoVeiculoBuscado = (ENDERECO +
                    tipoVeiculo +
                    "/marcas/" +
                    codigoMarcaParaBusca +
                    "/modelos/" +
                    codigoModelo +
                    "/anos/" +
                    veiculoBuscado);

            System.out.println(enderecoVeiculoBuscado);

            String jsonVeiculo = consumoDados.obterDados(enderecoVeiculoBuscado);

            VeiculoTransicao veiculoTransicao = converteDados.obterDados(jsonVeiculo, VeiculoTransicao.class);

            Veiculo veiculo = new Veiculo(veiculoTransicao);

            System.out.println(veiculo);
        } catch (RuntimeException e) {
            System.out.println("Erro ao processar dados de API: " + e.getMessage());;
        }

    }

}
