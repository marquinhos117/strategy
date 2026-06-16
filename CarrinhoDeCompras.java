public class CarrinhoDeCompras {
    private double pesoTotal;
    
    // Composição: atributo privado apontando para a interface
    private EstrategiaFrete estrategiaFrete;

    public CarrinhoDeCompras(double pesoTotal) {
        this.pesoTotal = pesoTotal;
    }

    // Troca de algoritmo em Runtime via Setter
    public void setEstrategiaFrete(EstrategiaFrete estrategiaFrete) {
        this.estrategiaFrete = estrategiaFrete;
    }

    public void realizarPagamento() {
        if (estrategiaFrete == null) {
            System.out.println("Erro: Estratégia de frete não definida.");
            return;
        }
        double valorFrete = estrategiaFrete.calcular(pesoTotal);
        System.out.println("Valor do Frete: R$ " + valorFrete);
    }
}
