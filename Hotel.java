package SistemaHotel;

import java.util.Scanner;

/**
 * Classe Hotel
 * Classe principal responsavel pelo gerenciamento do sistema.
 * Aplica: abstracao (centraliza operacoes), reutilizacao (usa Quarto, Hospede, ProdutoFrigobar).
 * Estrutura de dados: apenas arrays (sem ArrayList, List, Map etc.).
 */
public class Hotel {

    // Arrays obrigatorios definidos pelo projeto
    private Quarto[]          quartos  = new Quarto[100];
    private ProdutoFrigobar[] produtos = new ProdutoFrigobar[20];

    private int totalProdutos = 0;

    // -------------------------
    // Construtor
    // -------------------------

    public Hotel() {
        // Quartos numerados de 1 a 100 (indice 0 = quarto 1)
        for (int i = 0; i < quartos.length; i++) {
            quartos[i] = new Quarto(i + 1);
        }

        // Produtos pre-cadastrados no frigobar
        adicionarProduto(new ProdutoFrigobar("Agua mineral 500ml", 5.00,  30));
        adicionarProduto(new ProdutoFrigobar("Refrigerante lata",  8.00,  20));
        adicionarProduto(new ProdutoFrigobar("Suco de laranja",    9.50,  15));
        adicionarProduto(new ProdutoFrigobar("Cerveja long neck", 12.00,  25));
        adicionarProduto(new ProdutoFrigobar("Barra de chocolate", 7.00,  18));
        adicionarProduto(new ProdutoFrigobar("Amendoim salgado",   6.50,  20));
        adicionarProduto(new ProdutoFrigobar("Batata chips",        6.00, 22));
        adicionarProduto(new ProdutoFrigobar("Vinho tinto mini",  25.00,  10));
    }

    // ----------------------------------------------------------
    // Metodo auxiliar: adiciona produto ao array
    // ----------------------------------------------------------

    private void adicionarProduto(ProdutoFrigobar p) {
        if (totalProdutos < produtos.length) {
            produtos[totalProdutos] = p;
            totalProdutos++;
        }
    }

    // ----------------------------------------------------------
    // Metodo auxiliar: busca quarto pelo numero (1-100)
    // ----------------------------------------------------------

    private Quarto buscarQuarto(int numero) {
        if (numero < 1 || numero > 100) return null;
        return quartos[numero - 1];
    }

    // ----------------------------------------------------------
    // Metodo auxiliar: le um numero inteiro do teclado
    // ----------------------------------------------------------

    private int lerInteiro(Scanner sc) {
        int valor = sc.nextInt();
        sc.nextLine(); // consome o Enter que sobra apos nextInt
        return valor;
    }

    // ==========================================================
    // 1. RESERVAR QUARTO
    // ==========================================================

    public void reservarQuarto(Scanner sc) {
        System.out.println("\n--- RESERVAR QUARTO ---");

        System.out.print("Nome do hospede  : ");
        String nome = sc.nextLine();

        System.out.print("E-mail           : ");
        String email = sc.nextLine();

        System.out.print("Telefone         : ");
        String telefone = sc.nextLine();

        System.out.print("Numero do quarto (1-100): ");
        int numero = lerInteiro(sc);

        Quarto q = buscarQuarto(numero);
        if (q == null) {
            System.out.println("  Numero de quarto invalido.");
            return;
        }
        if (q.isOcupado()) {
            System.out.println("  Quarto " + numero + " ja esta ocupado.");
            return;
        }

        Hospede h = new Hospede(nome, email, telefone);
        q.reservarQuarto(h);

        System.out.println("  Reserva realizada! Quarto " + numero + " reservado para " + nome + ".");
    }

    // ==========================================================
    // 2. CANCELAR RESERVA
    // ==========================================================

    public void cancelarReserva(Scanner sc) {
        System.out.println("\n--- CANCELAR RESERVA ---");
        System.out.print("Numero do quarto: ");
        int numero = lerInteiro(sc);

        Quarto q = buscarQuarto(numero);
        if (q == null) {
            System.out.println("  Numero de quarto invalido.");
            return;
        }
        if (!q.isOcupado()) {
            System.out.println("  Quarto " + numero + " ja esta livre.");
            return;
        }

        String nomeHospede = q.getHospede().getNome();
        q.cancelarReserva();
        System.out.println("  Reserva de " + nomeHospede + " cancelada. Quarto " + numero + " liberado.");
    }

    // ==========================================================
    // 3. LISTAR RESERVAS
    // ==========================================================

    public void listarReservas() {
        System.out.println("\n--- LISTA DE RESERVAS ---");
        boolean algumOcupado = false;
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i].isOcupado()) {
                quartos[i].exibirResumo();
                algumOcupado = true;
            }
        }
        if (!algumOcupado) {
            System.out.println("  Nenhum quarto ocupado no momento.");
        }
    }

    // ==========================================================
    // 4. CONSULTAR HOSPEDE
    // ==========================================================

    public void consultarHospede(Scanner sc) {
        System.out.println("\n--- CONSULTAR HOSPEDE ---");
        System.out.print("Numero do quarto: ");
        int numero = lerInteiro(sc);

        Quarto q = buscarQuarto(numero);
        if (q == null) {
            System.out.println("  Numero de quarto invalido.");
            return;
        }

        System.out.println("  Quarto: " + numero);
        q.consultarHospede();
    }

    // ==========================================================
    // 5. EDITAR DADOS DO HOSPEDE
    // ==========================================================

    public void editarHospede(Scanner sc) {
        System.out.println("\n--- EDITAR DADOS DO HOSPEDE ---");
        System.out.print("Numero do quarto: ");
        int numero = lerInteiro(sc);

        Quarto q = buscarQuarto(numero);
        if (q == null || !q.isOcupado()) {
            System.out.println("  Quarto invalido ou livre.");
            return;
        }

        Hospede h = q.getHospede();
        System.out.println("  Dados atuais:");
        h.exibirDados();
        System.out.println("  (Deixe em branco para manter o valor atual)");

        System.out.print("Novo nome [" + h.getNome() + "]: ");
        String novoNome = sc.nextLine();
        if (!novoNome.equals("")) h.setNome(novoNome);

        System.out.print("Novo e-mail [" + h.getEmail() + "]: ");
        String novoEmail = sc.nextLine();
        if (!novoEmail.equals("")) h.setEmail(novoEmail);

        System.out.print("Novo telefone [" + h.getTelefone() + "]: ");
        String novoTel = sc.nextLine();
        if (!novoTel.equals("")) h.setTelefone(novoTel);

        System.out.println("  Dados atualizados com sucesso!");
    }

    // ==========================================================
    // 6. LISTAR PRODUTOS DO FRIGOBAR
    // ==========================================================

    public void listarProdutosFrigobar() {
        System.out.println("\n--- PRODUTOS DO FRIGOBAR ---");
        for (int i = 0; i < totalProdutos; i++) {
            System.out.print("  [" + (i + 1) + "] ");
            produtos[i].exibirProduto();
        }
    }

    // ==========================================================
    // 7. REGISTRAR CONSUMO DO FRIGOBAR
    // ==========================================================

    public void registrarConsumoFrigobar(Scanner sc) {
        System.out.println("\n--- REGISTRAR CONSUMO DO FRIGOBAR ---");

        System.out.print("Numero do quarto: ");
        int numQuarto = lerInteiro(sc);
        Quarto q = buscarQuarto(numQuarto);
        if (q == null || !q.isOcupado()) {
            System.out.println("  Quarto invalido ou livre.");
            return;
        }

        listarProdutosFrigobar();
        System.out.print("Numero do produto: ");
        int numProd = lerInteiro(sc);
        if (numProd < 1 || numProd > totalProdutos) {
            System.out.println("  Produto invalido.");
            return;
        }

        ProdutoFrigobar p = produtos[numProd - 1];

        System.out.print("Quantidade consumida: ");
        int qtd = lerInteiro(sc);
        if (qtd <= 0) {
            System.out.println("  Quantidade invalida.");
            return;
        }
        if (qtd > p.getQuantidade()) {
            System.out.println("  Estoque insuficiente. Disponivel: " + p.getQuantidade());
            return;
        }

        ConsumoFrigobar consumo = new ConsumoFrigobar(numQuarto, p, qtd);
        consumo.registrarConsumo();
        double valor = consumo.calcularValorConsumo();
        q.adicionarConsumo(valor);

        System.out.println("  Consumo registrado: " + p.getNomeProduto() +
                           " x" + qtd + " = R$ " + valor);
        consumo.exibirConsumo();
    }

    // ==========================================================
    // 8. CALCULAR VALOR TOTAL DO QUARTO
    // ==========================================================

    public void calcularTotalQuarto(Scanner sc) {
        System.out.println("\n--- VALOR TOTAL DO QUARTO ---");
        System.out.print("Numero do quarto: ");
        int numero = lerInteiro(sc);

        Quarto q = buscarQuarto(numero);
        if (q == null) {
            System.out.println("  Numero de quarto invalido.");
            return;
        }
        if (!q.isOcupado()) {
            System.out.println("  Quarto " + numero + " esta livre.");
            return;
        }

        System.out.println("  Hospede: " + q.getHospede().getNome());
        System.out.println("  Total consumido no frigobar: R$ " + q.getValorConsumido());
    }
}
