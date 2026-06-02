package SistemaHotel;
/**
 * Classe Quarto
 * Representa um quarto do hotel.
 * Aplica: associacao entre objetos (Quarto possui um Hospede),
 *         delegacao de responsabilidade (quarto gerencia reserva; hospede gerencia proprios dados).
 */
public class Quarto {

    // Atributos privados
    private int     numero;
    private boolean ocupado;
    private Hospede hospede;
    private double  valorConsumido;

    // -------------------------
    // Construtor
    // -------------------------

    public Quarto(int numero) {
        this.numero         = numero;
        this.ocupado        = false;
        this.hospede        = null;
        this.valorConsumido = 0.0;
    }

    // -------------------------
    // Getters e Setters
    // -------------------------

    public int     getNumero()         { return numero; }
    public boolean isOcupado()         { return ocupado; }
    public Hospede getHospede()        { return hospede; }
    public double  getValorConsumido() { return valorConsumido; }

    // -------------------------
    // Metodos de negocio
    // -------------------------

    /**
     * Reserva o quarto para um hospede.
     * Verifica disponibilidade antes de registrar.
     */
    public boolean reservarQuarto(Hospede hospede) {
        if (ocupado) {
            return false;
        }
        this.hospede        = hospede;
        this.ocupado        = true;
        this.valorConsumido = 0.0;
        return true;
    }

    /**
     * Cancela a reserva do quarto, liberando-o.
     */
    public boolean cancelarReserva() {
        if (!ocupado) {
            return false;
        }
        this.hospede        = null;
        this.ocupado        = false;
        this.valorConsumido = 0.0;
        return true;
    }

    /**
     * Exibe os dados do hospede hospedado no quarto.
     * Delegacao: o Hospede e responsavel por exibir os proprios dados.
     */
    public void consultarHospede() {
        if (!ocupado || hospede == null) {
            System.out.println("  Quarto " + numero + " esta livre.");
            return;
        }
        System.out.println("  === Hospede do Quarto " + numero + " ===");
        hospede.exibirDados();
        System.out.println("  Consumo frigobar: R$ " + valorConsumido);
    }

    /**
     * Adiciona valor ao consumo do quarto.
     */
    public void adicionarConsumo(double valor) {
        this.valorConsumido += valor;
    }

    /**
     * Exibe um resumo do quarto (numero, status, hospede, consumo).
     */
    public void exibirResumo() {
        if (!ocupado) {
            System.out.println("  Quarto " + numero + " | Livre");
        } else {
            System.out.println("  Quarto " + numero +
                               " | Ocupado | Hospede: " + hospede.getNome() +
                               " | Consumo: R$ " + valorConsumido);
        }
    }
}