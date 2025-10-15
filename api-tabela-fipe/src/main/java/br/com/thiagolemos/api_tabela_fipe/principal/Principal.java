package br.com.thiagolemos.api_tabela_fipe.principal;

import br.com.thiagolemos.api_tabela_fipe.models.DadosAnos;
import br.com.thiagolemos.api_tabela_fipe.models.DadosVeiculos;
import br.com.thiagolemos.api_tabela_fipe.models.DadosMarcas;
import br.com.thiagolemos.api_tabela_fipe.models.DadosModelos;
import br.com.thiagolemos.api_tabela_fipe.service.ConsumoApi;
import br.com.thiagolemos.api_tabela_fipe.service.ConverteDados;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private String json = "";
    private ConverteDados conversor = new ConverteDados();
    private ConsumoApi consumo = new ConsumoApi();

    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1";

    public void exibeMenu(){

        System.out.println("Bem vindo a Consulta da Tabela Fipe!");
        System.out.println("Opções:\nCarro\nMoto\nCaminhão");
        var opcao = leitura.nextLine();

        switch (opcao.toLowerCase()) {
            case "carro" -> {
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas");
                DadosMarcas[] dadosMarcas = conversor.obterDados(json, DadosMarcas[].class);
                for (DadosMarcas dadosmarcas : dadosMarcas) {
                    System.out.println("Código: " + dadosmarcas.codigo() + ", Marca: " + dadosmarcas.nome());
                }
                System.out.println("Agora digite o código da Marca Desejada: ");
                var codigo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos");
                DadosModelos modelos = conversor.obterDados(json, DadosModelos.class);
                List<DadosMarcas> dadosmarcas = modelos.modelos();
                for (DadosMarcas d : dadosmarcas){
                    System.out.println("Código: " + d.codigo() + ", Marca: " + d.nome());
                }
                System.out.println("Agora digite o código da modelo Desejada: ");
                var codigoModelo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos");
                DadosAnos[] modelosAnos = conversor.obterDados(json, DadosAnos[].class);
                for (DadosAnos dadosAnos : modelosAnos){
                    System.out.println("Código: " + dadosAnos.codigo() + ", Ano: " + dadosAnos.nome());
                }
                System.out.println("Agora digite o código do ano Desejado: ");
                var codigoAno = leitura.next();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos/" + codigoAno);
                DadosVeiculos modelosCarro = conversor.obterDados(json, DadosVeiculos.class);
                System.out.println("Valor: " + modelosCarro.valor() + "\nMarca: " + modelosCarro.marca() + "\nModelo: " + modelosCarro.modelo()
                + "\nCombustivel: " + modelosCarro.combustivel() + "\nMês de Referência: " + modelosCarro.mesReferencia());





            }
            case "moto" -> {
                json = ConsumoApi.obterDados(ENDERECO + "/motos/marcas");
                DadosMarcas[] dadosMarcas = conversor.obterDados(json, DadosMarcas[].class);
                for (DadosMarcas dadosmarcas : dadosMarcas) {
                    System.out.println("Código: " + dadosmarcas.codigo() + ", Marca: " + dadosmarcas.nome());
                }
                System.out.println("Agora digite o código da Marca Desejada: ");
                var codigo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/motos/marcas/" + codigo + "/modelos");
                DadosModelos modelos = conversor.obterDados(json, DadosModelos.class);
                List<DadosMarcas> dadosmarcas = modelos.modelos();
                for (DadosMarcas d : dadosmarcas){
                    System.out.println("Código: " + d.codigo() + ", Marca: " + d.nome());
                }
                System.out.println("Agora digite o código da modelo Desejada: ");
                var codigoModelo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/motos/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos");
                DadosAnos[] modelosAnos = conversor.obterDados(json, DadosAnos[].class);
                for (DadosAnos dadosAnos : modelosAnos){
                    System.out.println("Código: " + dadosAnos.codigo() + ", Ano: " + dadosAnos.nome());
                }
                System.out.println("Agora digite o código do ano Desejado: ");
                var codigoAno = leitura.next();
                json = ConsumoApi.obterDados(ENDERECO + "/motos/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos/" + codigoAno);
                DadosVeiculos modelosCarro = conversor.obterDados(json, DadosVeiculos.class);
                System.out.println("Valor: " + modelosCarro.valor() + "\nMarca: " + modelosCarro.marca() + "\nModelo: " + modelosCarro.modelo()
                        + "\nCombustivel: " + modelosCarro.combustivel() + "\nMês de Referência: " + modelosCarro.mesReferencia());

            }
            case "caminhao", "caminhão" -> {
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas");
                DadosMarcas[] dadosMarcas = conversor.obterDados(json, DadosMarcas[].class);
                for (DadosMarcas dadosmarcas : dadosMarcas) {
                    System.out.println("Código: " + dadosmarcas.codigo() + ", Marca: " + dadosmarcas.nome());
                }
                System.out.println("Agora digite o código da Marca Desejada: ");
                var codigo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos");
                DadosModelos modelos = conversor.obterDados(json, DadosModelos.class);
                List<DadosMarcas> dadosmarcas = modelos.modelos();
                for (DadosMarcas d : dadosmarcas){
                    System.out.println("Código: " + d.codigo() + ", Marca: " + d.nome());
                }
                System.out.println("Agora digite o código da modelo Desejada: ");
                var codigoModelo = leitura.nextInt();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos");
                DadosAnos[] modelosAnos = conversor.obterDados(json, DadosAnos[].class);
                for (DadosAnos dadosAnos : modelosAnos){
                    System.out.println("Código: " + dadosAnos.codigo() + ", Ano: " + dadosAnos.nome());
                }
                System.out.println("Agora digite o código do ano Desejado: ");
                var codigoAno = leitura.next();
                json = ConsumoApi.obterDados(ENDERECO + "/caminhoes/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos/" + codigoAno);
                DadosVeiculos modelosCarro = conversor.obterDados(json, DadosVeiculos.class);
                System.out.println("Valor: " + modelosCarro.valor() + "\nMarca: " + modelosCarro.marca() + "\nModelo: " + modelosCarro.modelo()
                        + "\nCombustivel: " + modelosCarro.combustivel() + "\nMês de Referência: " + modelosCarro.mesReferencia());

            }
            default -> {
                System.out.println("Opção inválida...");
            }
        }



    }

}

