import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Simulação de Frete (Strategy Pattern) ===");
        System.out.print("Informe o peso total (kg): ");
        double peso = scanner.nextDouble();

        // Instancia o Contexto
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras(peso);

        System.out.println("\nSelecione o tipo de frete:");
        System.out.println("1 - Normal (Abordagem Clássica)");
        System.out.println("2 - Expresso (Abordagem Clássica)");
        System.out.println("3 - Econômico Fixo R$ 20.00 (Evolução Moderna - Lambda)");
        System.out.println("4 - Frete Amigo 50% do peso (Evolução Moderna - Lambda)");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();

        // Troca da estratégia em Runtime com base na escolha
        switch (opcao) {
            case 1:
                // Abordagem Clássica via Classe Concreta
                carrinho.setEstrategiaFrete(new FreteNormal());
                break;
            case 2:
                carrinho.setEstrategiaFrete(new FreteExpresso());
                break;
            case 3:
                // Evolução Moderna via Lambda (Implementação inline)
                carrinho.setEstrategiaFrete(p -> 20.0);
                break;
            case 4:
                // Evolução Moderna via Lambda (Cálculo dinâmico)
                carrinho.setEstrategiaFrete(p -> p * 0.5);
                break;
            default:
                System.out.println("Opção inválida!");
                scanner.close();
                return;
        }

        // Execução do algoritmo selecionado
        carrinho.realizarPagamento();
        
        scanner.close();
    }
}
