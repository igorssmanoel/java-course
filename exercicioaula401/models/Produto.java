package exercicioaula401.models;

// Exercício 1 — Classe Produto
// Crie uma classe Produto com:
// private String nome
// private double preco
// Construtor Produto(String nome, double preco)
// Getter getNome() e setter setNome()
// Getter getPreco() e setter setPreco()
// Método void exibir() que imprime "Produto: <nome> — R$ <preco>"
// No main, crie dois produtos e chame exibir().
// Saída esperada:
// Produto: Teclado — R$ 150.00
// Produto: Mouse — R$ 80.00
public class Produto {

    private String nome;
    private double preco;

    public Produto() {
    }

    public Produto(String nome) {
        this.nome = nome;
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void exibir() {
        String resultado = String.format("Produto: %s — R$ %.2f", this.nome, this.preco);
        System.out.println(resultado);
    }
}
