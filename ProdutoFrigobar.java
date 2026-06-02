package SistemaHotel;

/**
 * Classe ProdutoFrigobar
 * Representa um produto disponivel no frigobar do hotel.
 * Aplica: encapsulamento, getters/setters, sobrecarga de construtores,
 *         delegacao de responsabilidade (cuida apenas dos proprios dados).
 */
public class ProdutoFrigobar {

    // Atributos privados (encapsulamento)
    private String nomeProduto;
    private double preco;
    private int    quantidade;

    // -------------------------
    // Construtores (sobrecarga)
    // -------------------------

    /** Construtor vazio (padrao) */
    public ProdutoFrigobar() {
        this.nomeProduto = "";
        this.preco       = 0.0;
        this.quantidade  = 0;
    }

    /** Construtor com todos os parametros */
    public ProdutoFrigobar(String nomeProduto, double preco, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.preco       = preco;
        this.quantidade  = quantidade;
    }

    /** Construtor sem quantidade (sobrecarga) */
    public ProdutoFrigobar(String nomeProduto, double preco) {
        this.nomeProduto = nomeProduto;
        this.preco       = preco;
        this.quantidade  = 0;
    }

    // -------------------------
    // Getters e Setters
    // -------------------------

    public String getNomeProduto()               { return nomeProduto; }
    public void   setNomeProduto(String nome)    { this.nomeProduto = nome; }

    public double getPreco()                     { return preco; }
    public void   setPreco(double preco)         { this.preco = preco; }

    public int    getQuantidade()                { return quantidade; }
    public void   setQuantidade(int quantidade)  { this.quantidade = quantidade; }

    // -------------------------
    // Metodos de negocio
    // -------------------------

    /**
     * Calcula o valor total de uma quantidade consumida do produto.
     * Delegacao: a classe produto e responsavel pelo calculo do proprio preco.
     */
    public double calcularTotal(int qtdConsumida) {
        return preco * qtdConsumida;
    }

    /** Exibe as informacoes do produto */
    public void exibirProduto() {
        System.out.println("  Produto: " + nomeProduto +
                           " | Preco: R$ " + preco +
                           " | Estoque: " + quantidade);
    }
}