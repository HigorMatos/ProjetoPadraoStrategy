package strategy;

public class FedexStrategy implements FreteStrategy {
    @Override
    public double calcularFrete(double valor) {
        return valor * 0.15; // 15% do valor da compra
    }
}
