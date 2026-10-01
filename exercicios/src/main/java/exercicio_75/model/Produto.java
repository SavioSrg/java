package exercicio_75.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Produto {
    private String nome;
    private double preco;
    private String categoria;
    private List<String> tags;

    public Produto(String nome, double preco, String categoria, List<String> tags) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.tags = new ArrayList<>(tags);
    }
    public Produto(String nome, double preco, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.tags = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public List<String> getTags() {
        return List.copyOf(tags);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Produto produto)) return false;
        return Double.compare(preco, produto.preco) == 0 && Objects.equals(nome, produto.nome) && Objects.equals(categoria, produto.categoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, preco, categoria);
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco + " " + getTags();
    }
}