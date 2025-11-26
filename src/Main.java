public class Main {
    
    public static void main(String[] args) {
        exibirMenu();
        
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║         EXECUTANDO TODOS OS DESAFIOS               ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
        
        // DESAFIO 1: Cálculo de Comissões
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    DESAFIO 1");
        System.out.println("           CÁLCULO DE COMISSÕES DE VENDEDORES");
        System.out.println("=".repeat(60));
        executarDesafio1();
        
        aguardarContinuacao();
        
        // DESAFIO 2: Gerenciamento de Estoque
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    DESAFIO 2");
        System.out.println("           SISTEMA DE GERENCIAMENTO DE ESTOQUE");
        System.out.println("=".repeat(60));
        executarDesafio2();
        
        aguardarContinuacao();
        
        // DESAFIO 3: Cálculo de Juros
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    DESAFIO 3");
        System.out.println("              CÁLCULO DE JUROS E MULTAS");
        System.out.println("=".repeat(60));
        executarDesafio3();
        
        exibirRodape();
    }
    
    private static void exibirMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║        RESOLUÇÃO DOS DESAFIOS TÉCNICOS             ║");
        System.out.println("║                                                    ║");
        System.out.println("║   Este programa resolve os 3 desafios propostos:   ║");
        System.out.println("║                                                    ║");
        System.out.println("║   1️⃣  Cálculo de Comissões de Vendedores         ║");
        System.out.println("║   2️⃣  Sistema de Gerenciamento de Estoque        ║");
        System.out.println("║   3️⃣  Cálculo de Juros e Multas                  ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
    
    private static void executarDesafio1() {
        String jsonVendas = """
        {
            "vendas": [
                { "vendedor": "João Silva", "valor": 1200.50 },
                { "vendedor": "João Silva", "valor": 950.75 },
                { "vendedor": "João Silva", "valor": 1800.00 },
                { "vendedor": "João Silva", "valor": 1400.30 },
                { "vendedor": "João Silva", "valor": 1100.90 },
                { "vendedor": "João Silva", "valor": 1550.00 },
                { "vendedor": "João Silva", "valor": 1700.80 },
                { "vendedor": "João Silva", "valor": 250.30 },
                { "vendedor": "João Silva", "valor": 480.75 },
                { "vendedor": "João Silva", "valor": 320.40 },
                
                { "vendedor": "Maria Souza", "valor": 2100.40 },
                { "vendedor": "Maria Souza", "valor": 1350.60 },
                { "vendedor": "Maria Souza", "valor": 950.20 },
                { "vendedor": "Maria Souza", "valor": 1600.75 },
                { "vendedor": "Maria Souza", "valor": 1750.00 },
                { "vendedor": "Maria Souza", "valor": 1450.90 },
                { "vendedor": "Maria Souza", "valor": 400.50 },
                { "vendedor": "Maria Souza", "valor": 180.20 },
                { "vendedor": "Maria Souza", "valor": 90.75 },
                
                { "vendedor": "Carlos Oliveira", "valor": 800.50 },
                { "vendedor": "Carlos Oliveira", "valor": 1200.00 },
                { "vendedor": "Carlos Oliveira", "valor": 1950.30 },
                { "vendedor": "Carlos Oliveira", "valor": 1750.80 },
                { "vendedor": "Carlos Oliveira", "valor": 1300.60 },
                { "vendedor": "Carlos Oliveira", "valor": 300.40 },
                { "vendedor": "Carlos Oliveira", "valor": 500.00 },
                { "vendedor": "Carlos Oliveira", "valor": 125.75 },
                
                { "vendedor": "Ana Lima", "valor": 1000.00 },
                { "vendedor": "Ana Lima", "valor": 1100.50 },
                { "vendedor": "Ana Lima", "valor": 1250.75 },
                { "vendedor": "Ana Lima", "valor": 1400.20 },
                { "vendedor": "Ana Lima", "valor": 1550.90 },
                { "vendedor": "Ana Lima", "valor": 1650.00 },
                { "vendedor": "Ana Lima", "valor": 75.30 },
                { "vendedor": "Ana Lima", "valor": 420.90 },
                { "vendedor": "Ana Lima", "valor": 315.40 }
            ]
        }
        """;
        
        CalculoComissao.calcularComissoes(jsonVendas);
    }
    
    private static void executarDesafio2() {
        String jsonEstoque = """
        {
            "estoque": [
                {
                    "codigoProduto": 101,
                    "descricaoProduto": "Caneta Azul",
                    "estoque": 150
                },
                {
                    "codigoProduto": 102,
                    "descricaoProduto": "Caderno Universitário",
                    "estoque": 75
                },
                {
                    "codigoProduto": 103,
                    "descricaoProduto": "Borracha Branca",
                    "estoque": 200
                },
                {
                    "codigoProduto": 104,
                    "descricaoProduto": "Lápis Preto HB",
                    "estoque": 320
                },
                {
                    "codigoProduto": 105,
                    "descricaoProduto": "Marcador de Texto Amarelo",
                    "estoque": 90
                }
            ]
        }
        """;
        
        GerenciamentoEstoque.carregarEstoque(jsonEstoque);
        
        System.out.println("\n>>> Realizando Movimentações de Estoque <<<\n");
        
        GerenciamentoEstoque.registrarEntrada(101, 50, "Compra fornecedor - NF 12345");
        GerenciamentoEstoque.registrarSaida(102, 20, "Venda cliente XYZ - Pedido 7890");
        GerenciamentoEstoque.registrarEntrada(103, 100, "Devolução cliente");
        GerenciamentoEstoque.registrarSaida(104, 50, "Transferência filial");
        
        GerenciamentoEstoque.exibirEstoqueAtual();
        GerenciamentoEstoque.exibirHistorico();
    }
    
    private static void executarDesafio3() {
        CalculoJuros.demonstrarCalculos();
    }
    
    private static void aguardarContinuacao() {
        System.out.println("\n[Pressione Enter para continuar...]");
        try {
            System.in.read();
        } catch (Exception e) {
            // Ignora exceção
        }
    }
    
    private static void exibirRodape() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("             TODOS OS DESAFIOS CONCLUÍDOS! ✓");
        System.out.println("=".repeat(60));
        System.out.println("\n✓ Desafio 1: Comissões calculadas com sucesso");
        System.out.println("✓ Desafio 2: Sistema de estoque funcionando");
        System.out.println("✓ Desafio 3: Cálculo de juros implementado");
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
}
