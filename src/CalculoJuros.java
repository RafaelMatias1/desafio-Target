import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class CalculoJuros {
    
    private static final double TAXA_MULTA_DIA = 0.025; // 2,5% ao dia
    
    public static void main(String[] args) {
        // Exemplos de uso
        demonstrarCalculos();
        
        // Modo interativo
        // executarModoInterativo();
    }
    
    public static void demonstrarCalculos() {
        System.out.println("=================================================");
        System.out.println("        SISTEMA DE CÁLCULO DE JUROS");
        System.out.println("          Taxa de Multa: 2,5% ao dia");
        System.out.println("=================================================\n");
        
        // Exemplo 1: Boleto vencido há 5 dias
        calcularJuros(1000.00, "15/11/2025");
        
        // Exemplo 2: Boleto vencido há 10 dias
        calcularJuros(2500.00, "10/11/2025");
        
        // Exemplo 3: Boleto vencido há 1 mês
        calcularJuros(5000.00, "26/10/2025");
        
        // Exemplo 4: Boleto vencido há 3 dias
        calcularJuros(750.00, "23/11/2025");
        
        // Exemplo 5: Boleto ainda não vencido
        calcularJuros(1500.00, "30/11/2025");
    }
    
    public static void calcularJuros(double valorOriginal, String dataVencimento) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataVenc = LocalDate.parse(dataVencimento, formatter);
        LocalDate dataHoje = LocalDate.now();
        
        System.out.println("-------------------------------------------------");
        System.out.printf("Valor Original: R$ %.2f\n", valorOriginal);
        System.out.printf("Data de Vencimento: %s\n", dataVencimento);
        System.out.printf("Data Atual: %s\n", dataHoje.format(formatter));
        
        // Calcula dias de atraso
        long diasAtraso = ChronoUnit.DAYS.between(dataVenc, dataHoje);
        
        if (diasAtraso <= 0) {
            System.out.println("\nStatus: PAGAMENTO EM DIA");
            System.out.printf("Valor a Pagar: R$ %.2f\n", valorOriginal);
            System.out.println("Não há multa a ser aplicada.");
        } else {
            // Calcula multa
            double percentualMulta = diasAtraso * TAXA_MULTA_DIA;
            double valorMulta = valorOriginal * percentualMulta;
            double valorTotal = valorOriginal + valorMulta;
            
            System.out.println("\n⚠️  Status: PAGAMENTO EM ATRASO");
            System.out.printf("Dias de Atraso: %d dias\n", diasAtraso);
            System.out.printf("Taxa de Multa Aplicada: %.2f%% (%.1f%% x %d dias)\n", 
                percentualMulta * 100, TAXA_MULTA_DIA * 100, diasAtraso);
            System.out.println();
            System.out.printf("Valor Original:     R$ %10.2f\n", valorOriginal);
            System.out.printf("Valor da Multa:     R$ %10.2f\n", valorMulta);
            System.out.println("                    ----------------");
            System.out.printf("Valor Total a Pagar: R$ %10.2f\n", valorTotal);
            
            // Mostra informações adicionais
            double acrescimoPercentual = (valorMulta / valorOriginal) * 100;
            System.out.printf("\nAcréscimo: +%.2f%%\n", acrescimoPercentual);
        }
        
        System.out.println("-------------------------------------------------\n");
    }
    
    public static void executarModoInterativo() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        System.out.println("\n=================================================");
        System.out.println("     MODO INTERATIVO - CÁLCULO DE JUROS");
        System.out.println("=================================================\n");
        
        while (true) {
            System.out.print("Digite o valor original (ou 0 para sair): R$ ");
            double valor = scanner.nextDouble();
            
            if (valor == 0) {
                System.out.println("\nEncerrando o sistema...");
                break;
            }
            
            scanner.nextLine(); // Limpa buffer
            
            System.out.print("Digite a data de vencimento (dd/MM/yyyy): ");
            String dataVenc = scanner.nextLine();
            
            try {
                LocalDate.parse(dataVenc, formatter); // Valida formato
                System.out.println();
                calcularJuros(valor, dataVenc);
            } catch (Exception e) {
                System.out.println("ERRO: Data inválida! Use o formato dd/MM/yyyy\n");
            }
        }
        
        scanner.close();
    }
    
    // Método auxiliar para calcular apenas o valor total
    public static double calcularValorTotal(double valorOriginal, String dataVencimento) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataVenc = LocalDate.parse(dataVencimento, formatter);
        LocalDate dataHoje = LocalDate.now();
        
        long diasAtraso = ChronoUnit.DAYS.between(dataVenc, dataHoje);
        
        if (diasAtraso <= 0) {
            return valorOriginal;
        }
        
        double percentualMulta = diasAtraso * TAXA_MULTA_DIA;
        double valorMulta = valorOriginal * percentualMulta;
        
        return valorOriginal + valorMulta;
    }
    
    // Método auxiliar para calcular apenas a multa
    public static double calcularApenasMulta(double valorOriginal, String dataVencimento) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataVenc = LocalDate.parse(dataVencimento, formatter);
        LocalDate dataHoje = LocalDate.now();
        
        long diasAtraso = ChronoUnit.DAYS.between(dataVenc, dataHoje);
        
        if (diasAtraso <= 0) {
            return 0.0;
        }
        
        double percentualMulta = diasAtraso * TAXA_MULTA_DIA;
        return valorOriginal * percentualMulta;
    }
}
