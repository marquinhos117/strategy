public class FreteExpresso implements EstrategiaFrete {
    @Override
    public double calcular(double peso) {
        return peso * 3.5;
    }
}
