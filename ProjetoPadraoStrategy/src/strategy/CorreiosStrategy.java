package strategy;

public class CorreiosStrategy implements FreteStrategy {
    @Override
    public double calcularFrete(double valor) {
        return valor * 0.10; // 10% do valor da compra
    }
}
