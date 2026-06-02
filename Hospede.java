 sistemahotel;
/**
 * Classe Hospede
 * Representa um hospede do hotel.
 * Aplica: encapsulamento, getters/setters, sobrecarga de construtores.
 */
/**
 * Classe Hospede
 * Representa um hospede do hotel.
 * Aplica: encapsulamento, getters/setters, sobrecarga de construtores.
 */
public class Hospede {

    // Atributos privados (encapsulamento)
    private String nome;
    private String email;
    private String telefone;

    // -------------------------
    // Construtores (sobrecarga)
    // -------------------------

    /** Construtor vazio (padrao) */
    public Hospede() {
        this.nome     = "";
        this.email    = "";
        this.telefone = "";
    }

    /** Construtor com todos os parametros */
    public Hospede(String nome, String email, String telefone) {
        this.nome     = nome;
        this.email    = email;
        this.telefone = telefone;
    }

    /** Construtor apenas com nome (sobrecarga) */
    public Hospede(String nome) {
        this.nome     = nome;
        this.email    = "";
        this.telefone = "";
    }

    // -------------------------
    // Getters e Setters
    // -------------------------

    public String getNome()     { return nome; }
    public void   setNome(String nome)         { this.nome = nome; }

    public String getEmail()    { return email; }
    public void   setEmail(String email)       { this.email = email; }

    public String getTelefone() { return telefone; }
    public void   setTelefone(String telefone) { this.telefone = telefone; }

    // -------------------------
    // Metodo de exibicao
    // -------------------------

    /** Exibe os dados do hospede formatados */
    public void exibirDados() {
        System.out.println("  Nome     : " + nome);
        System.out.println("  E-mail   : " + email);
        System.out.println("  Telefone : " + telefone);
    }
}