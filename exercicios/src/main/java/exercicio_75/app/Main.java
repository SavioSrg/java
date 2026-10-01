package exercicio_75.app;

import exercicio_75.model.Produto;
import exercicio_75.service.ProdutoService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = List.of(
                new Produto("Mouse Gamer", 150.00, "Periféricos",
                        List.of("gamer", "sem fio", "ergonômico")),

                new Produto("Mousepad", 45.00, "Acessórios",
                        List.of("antiderrapante", "grande")),

                new Produto("Teclado Mecânico", 320.00, "Periféricos",
                        List.of("mecânico", "ergonômico", "gamer", "RGB")),

                new Produto("Cabo HDMI", 35.00, "Acessórios",
                        List.of("conectividade", "vídeo", "4K")),

                new Produto("Monitor 24", 850.00, "Monitores",
                        List.of("4K", "60Hz", "LED", "video")),

                new Produto("Fone de Ouvido", 80.00, "Áudio",
                        List.of("áudio", "estéreo", "com fio")),

                new Produto("Webcam Full HD", 210.00, "Periféricos",
                        List.of("Full HD", "vídeo", "USB")),

                new Produto("Suporte para Notebook", 90.00, "Acessórios",
                        List.of("ergonômico", "ajustável")),

                new Produto("Suporte para Notebook", 90.00, "Acessórios",
                        List.of("ergonômico", "ajustável"))
        );

        ProdutoService service = new ProdutoService();

        System.out.println(service.produtoPrecoFormatado(produtos));
        System.out.println(service.perifericosPorPreco(produtos, "Periféricos"));

        Map<String, Long> contagemCategoria = service.contagemPorCategoria(produtos);
        System.out.println(contagemCategoria);

        Map<String, Double> precoMedioCategoria = service.precoMedioPorCategoria(produtos);
        System.out.println(precoMedioCategoria);

        Map<String, Double> precoPorCategoria = service.somaPrecoPorCategoria(produtos);
        System.out.println(precoPorCategoria);

        Map<Boolean, List<Produto>> particionarPorPreco = service.particionarPorPreco(produtos, 500);
        System.out.println(particionarPorPreco.get(true));

//        Optional<Produto> produtoMaisCaro =
        service.produtoMaisCaro(produtos).ifPresentOrElse(
                produto -> System.out.println("Mais caro: " + produto.getNome()),
                () -> System.out.println("Lista vazia")
        );

        // String nomeProdutoMaisCaro = produtoMaisCaro.map(Produto::getNome).orElse("Nenhum produto encontrado");
        //System.out.println(nomeProdutoMaisCaro);

        Produto produtoEncontrado = service.buscarPorNomeOuFalhar(produtos, "Monitor 24");
        System.out.println(produtoEncontrado);

        List<String> categoriasUnicas = service.categoriasUnicas(produtos);
        System.out.println(categoriasUnicas);

        List<Produto> topMaisCaros = service.top3MaisCaros(produtos);
        System.out.println(topMaisCaros);

        List<Produto> pularDoisMaisBaratos = service.pularDoisMaisBaratos(produtos);
        System.out.println(pularDoisMaisBaratos);

        boolean existeprodutoCaro = service.existeProdutoCaro(produtos, 900);
        System.out.println(existeprodutoCaro);

        boolean todosComPrecoPositivo = service.todosComPrecoPositivo(produtos);
        System.out.println(todosComPrecoPositivo);

        boolean nenhumSemCategoria = service.nenhumSemCategoria(produtos);
        System.out.println(nenhumSemCategoria);

        double somarPrecosComReduce = service.somarPrecosComReduce(produtos);
        System.out.println(somarPrecosComReduce);

        List<String> todasTagsUnicas = service.todasTagsUnicas(produtos);
        System.out.println(todasTagsUnicas);

        Map<String, Double> nomeParaPreco = service.nomeParaPreco(produtos);
        System.out.println(nomeParaPreco);

        DoubleSummaryStatistics estatisticaDePreco = service.estatisticasDePreco(produtos);
        System.out.println(estatisticaDePreco);

        System.out.println(estatisticaDePreco.getMax());
        System.out.println(estatisticaDePreco.getAverage());
        System.out.println(estatisticaDePreco.getCount());
        }
}