package SistemaHotel;
/**
 * Classe ConsumoFrigobar
 * Registra o consumo de um produto do frigobar em um determinado quarto.
 * Aplica: reutilizacao de codigo (usa ProdutoFrigobar),
 *         delegacao de responsabilidade (produto cuida do preco; esta classe cuida do consumo).
 */
public class ConsumoFrigobar {

    // Atributos privados
    private int             numeroQuarto;
    private ProdutoFrigobar produto;
    private int             quantidadeConsumida;

    // -------------------------
    // Construtor
    // -------------------------

    public ConsumoFrigobar(int numeroQuarto, ProdutoFrigobar produto, int quantidadeConsumida) {
        this.numeroQuarto        = numeroQuarto;
        this.produto             = produto;
        this.quantidadeConsumida = quantidadeConsumida;
    }

    // -------------------------
    // Getters
    // -------------------------

    public int             getNumeroQuarto()        { return numeroQuarto; }
    public ProdutoFrigobar getProduto()             { return produto; }
    public int             getQuantidadeConsumida() { return quantidadeConsumida; }

    // -------------------------
    // Metodos de negocio
    // -------------------------

    /**
     * Registra o consumo: desconta estoque do produto.
     * Delegacao: o produto gerencia seu proprio estoque.
     */
    public void registrarConsumo() {
        int estoqueAtual = produto.getQuantidade();
        produto.setQuantidade(estoqueAtual - quantidadeConsumida);
    }

    /**
     * Calcula o valor total deste consumo.
     * Reutilizacao: delega o calculo de preco ao ProdutoFrigobar.
     */
    public double calcularValorConsumo() {
        return produto.calcularTotal(quantidadeConsumida);
    }

    /** Exibe o resumo do consumo */
    public void exibirConsumo() {
        System.out.println("  Quarto " + numeroQuarto +
                           " | Produto: " + produto.getNomeProduto() +
                           " | Qtd: " + quantidadeConsumida +
                           " | Total: R$ " + calcularValorConsumo());
    }
}