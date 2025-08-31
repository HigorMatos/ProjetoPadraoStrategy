package strategy;

public class TransportadoraStrategy implements FreteStrategy {
    @Override
    public double calcularFrete(double valor) {
        return 20.0; // Valor fixo
    }
}
