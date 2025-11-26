import org.json.JSONArray;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class CalculoComissao {
    
    public static void main(String[] args) {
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
        
        calcularComissoes(jsonVendas);
    }
    
    public static void calcularComissoes(String jsonVendas) {
        JSONObject obj = new JSONObject(jsonVendas);
        JSONArray vendas = obj.getJSONArray("vendas");
        
        Map<String, Double> comissoesPorVendedor = new HashMap<>();
        Map<String, Double> vendasTotaisPorVendedor = new HashMap<>();
        
        // Processa cada venda
        for (int i = 0; i < vendas.length(); i++) {
            JSONObject venda = vendas.getJSONObject(i);
            String vendedor = venda.getString("vendedor");
            double valor = venda.getDouble("valor");
            
            double comissao = calcularComissaoVenda(valor);
            
            comissoesPorVendedor.put(vendedor, 
                comissoesPorVendedor.getOrDefault(vendedor, 0.0) + comissao);
            vendasTotaisPorVendedor.put(vendedor, 
                vendasTotaisPorVendedor.getOrDefault(vendedor, 0.0) + valor);
        }
        
        // Exibe o relatório
        System.out.println("=================================================");
        System.out.println("     RELATÓRIO DE COMISSÕES - TIME COMERCIAL");
        System.out.println("=================================================\n");
        
        for (String vendedor : comissoesPorVendedor.keySet()) {
            double comissaoTotal = comissoesPorVendedor.get(vendedor);
            double vendasTotal = vendasTotaisPorVendedor.get(vendedor);
            
            System.out.printf("Vendedor: %s\n", vendedor);
            System.out.printf("  Total em Vendas: R$ %.2f\n", vendasTotal);
            System.out.printf("  Comissão Total:  R$ %.2f\n", comissaoTotal);
            System.out.println("-------------------------------------------------");
        }
        
        double comissaoGeral = comissoesPorVendedor.values().stream()
            .mapToDouble(Double::doubleValue).sum();
        double vendasGeral = vendasTotaisPorVendedor.values().stream()
            .mapToDouble(Double::doubleValue).sum();
        
        System.out.printf("\nTOTAL GERAL DE VENDAS: R$ %.2f\n", vendasGeral);
        System.out.printf("TOTAL GERAL DE COMISSÕES: R$ %.2f\n", comissaoGeral);
        System.out.println("=================================================\n");
    }
    
    private static double calcularComissaoVenda(double valorVenda) {
        if (valorVenda < 100.00) {
            return 0.0; // Sem comissão
        } else if (valorVenda < 500.00) {
            return valorVenda * 0.01; // 1% de comissão
        } else {
            return valorVenda * 0.05; // 5% de comissão
        }
    }
}
