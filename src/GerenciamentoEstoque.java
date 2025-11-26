import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciamentoEstoque {
    
    private static Map<Integer, Produto> estoque = new HashMap<>();
    private static List<Movimentacao> historicoMovimentacoes = new ArrayList<>();
    private static int contadorMovimentacao = 1;
    
    static class Produto {
        int codigoProduto;
        String descricaoProduto;
        int estoque;
        
        public Produto(int codigo, String descricao, int estoqueInicial) {
            this.codigoProduto = codigo;
            this.descricaoProduto = descricao;
            this.estoque = estoqueInicial;
        }
    }
    
    static class Movimentacao {
        int numeroIdentificador;
        LocalDateTime dataHora;
        int codigoProduto;
        String descricaoProduto;
        String tipoMovimentacao; // ENTRADA ou SAÍDA
        int quantidade;
        int estoqueAnterior;
        int estoqueAtual;
        String descricao;
        
        public Movimentacao(int id, int codigo, String descProduto, String tipo, 
                          int qtd, int estAnterior, int estAtual, String desc) {
            this.numeroIdentificador = id;
            this.dataHora = LocalDateTime.now();
            this.codigoProduto = codigo;
            this.descricaoProduto = descProduto;
            this.tipoMovimentacao = tipo;
            this.quantidade = qtd;
            this.estoqueAnterior = estAnterior;
            this.estoqueAtual = estAtual;
            this.descricao = desc;
        }
    }
    
    public static void main(String[] args) {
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
        
        carregarEstoque(jsonEstoque);
        
        // Simulando algumas movimentações para demonstração
        demonstrarSistema();
    }
    
    public static void carregarEstoque(String jsonEstoque) {
        JSONObject obj = new JSONObject(jsonEstoque);
        JSONArray produtos = obj.getJSONArray("estoque");
        
        for (int i = 0; i < produtos.length(); i++) {
            JSONObject prod = produtos.getJSONObject(i);
            int codigo = prod.getInt("codigoProduto");
            String descricao = prod.getString("descricaoProduto");
            int qtdEstoque = prod.getInt("estoque");
            
            estoque.put(codigo, new Produto(codigo, descricao, qtdEstoque));
        }
        
        System.out.println("=================================================");
        System.out.println("    SISTEMA DE GERENCIAMENTO DE ESTOQUE");
        System.out.println("=================================================\n");
        System.out.println("Estoque carregado com sucesso!");
        System.out.println("Total de produtos: " + estoque.size() + "\n");
    }
    
    public static int registrarEntrada(int codigoProduto, int quantidade, String descricao) {
        Produto produto = estoque.get(codigoProduto);
        
        if (produto == null) {
            System.out.println("ERRO: Produto não encontrado!");
            return -1;
        }
        
        int estoqueAnterior = produto.estoque;
        produto.estoque += quantidade;
        
        Movimentacao mov = new Movimentacao(
            contadorMovimentacao++,
            produto.codigoProduto,
            produto.descricaoProduto,
            "ENTRADA",
            quantidade,
            estoqueAnterior,
            produto.estoque,
            descricao
        );
        
        historicoMovimentacoes.add(mov);
        
        exibirMovimentacao(mov);
        
        return produto.estoque;
    }
    
    public static int registrarSaida(int codigoProduto, int quantidade, String descricao) {
        Produto produto = estoque.get(codigoProduto);
        
        if (produto == null) {
            System.out.println("ERRO: Produto não encontrado!");
            return -1;
        }
        
        if (produto.estoque < quantidade) {
            System.out.println("ERRO: Estoque insuficiente!");
            System.out.printf("Disponível: %d | Solicitado: %d\n", produto.estoque, quantidade);
            return -1;
        }
        
        int estoqueAnterior = produto.estoque;
        produto.estoque -= quantidade;
        
        Movimentacao mov = new Movimentacao(
            contadorMovimentacao++,
            produto.codigoProduto,
            produto.descricaoProduto,
            "SAÍDA",
            quantidade,
            estoqueAnterior,
            produto.estoque,
            descricao
        );
        
        historicoMovimentacoes.add(mov);
        
        exibirMovimentacao(mov);
        
        return produto.estoque;
    }
    
    private static void exibirMovimentacao(Movimentacao mov) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        System.out.println("\n-------------------------------------------------");
        System.out.println("MOVIMENTAÇÃO REGISTRADA COM SUCESSO!");
        System.out.println("-------------------------------------------------");
        System.out.printf("ID da Movimentação: #%d\n", mov.numeroIdentificador);
        System.out.printf("Data/Hora: %s\n", mov.dataHora.format(formatter));
        System.out.printf("Tipo: %s\n", mov.tipoMovimentacao);
        System.out.printf("Produto: [%d] %s\n", mov.codigoProduto, mov.descricaoProduto);
        System.out.printf("Quantidade: %d unidades\n", mov.quantidade);
        System.out.printf("Descrição: %s\n", mov.descricao);
        System.out.println("-------------------------------------------------");
        System.out.printf("Estoque Anterior: %d\n", mov.estoqueAnterior);
        System.out.printf("Estoque Atual:    %d\n", mov.estoqueAtual);
        System.out.printf("Variação: %s%d\n", 
            mov.tipoMovimentacao.equals("ENTRADA") ? "+" : "-", mov.quantidade);
        System.out.println("-------------------------------------------------\n");
    }
    
    public static void exibirEstoqueAtual() {
        System.out.println("\n=================================================");
        System.out.println("           POSIÇÃO ATUAL DO ESTOQUE");
        System.out.println("=================================================");
        
        for (Produto prod : estoque.values()) {
            System.out.printf("[%d] %-30s | Estoque: %d\n", 
                prod.codigoProduto, prod.descricaoProduto, prod.estoque);
        }
        System.out.println("=================================================\n");
    }
    
    public static void exibirHistorico() {
        System.out.println("\n=================================================");
        System.out.println("      HISTÓRICO DE MOVIMENTAÇÕES");
        System.out.println("=================================================");
        
        if (historicoMovimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
        } else {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (Movimentacao mov : historicoMovimentacoes) {
                System.out.printf("#%d | %s | %s | [%d] %s | Qtd: %d | Desc: %s\n",
                    mov.numeroIdentificador,
                    mov.dataHora.format(formatter),
                    mov.tipoMovimentacao,
                    mov.codigoProduto,
                    mov.descricaoProduto,
                    mov.quantidade,
                    mov.descricao
                );
            }
        }
        System.out.println("=================================================\n");
    }
    
    private static void demonstrarSistema() {
        // Demonstração de uso do sistema
        System.out.println("\n>>> INICIANDO DEMONSTRAÇÃO DO SISTEMA <<<\n");
        
        exibirEstoqueAtual();
        
        // Entrada de produtos
        registrarEntrada(101, 50, "Compra de fornecedor - Nota Fiscal 12345");
        registrarEntrada(103, 100, "Devolução de cliente");
        
        // Saída de produtos
        registrarSaida(102, 20, "Venda para cliente XYZ - Pedido 7890");
        registrarSaida(104, 50, "Transferência para filial");
        registrarSaida(105, 30, "Venda loja física");
        
        // Tentar saída com estoque insuficiente (para demonstrar validação)
        System.out.println("\n>>> Testando validação de estoque insuficiente <<<");
        registrarSaida(102, 1000, "Tentativa de saída maior que estoque");
        
        exibirEstoqueAtual();
        exibirHistorico();
    }
}
