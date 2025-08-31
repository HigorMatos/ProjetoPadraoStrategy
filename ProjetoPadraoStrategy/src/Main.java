import strategy.*;

public class Main {
    public static void main(String[] args) {
        // Escolhendo estratégias diferentes de cálculo de frete
        FreteStrategy freteCorreios = new CorreiosStrategy();
        FreteStrategy freteFedex = new FedexStrategy();
        FreteStrategy freteTransportadora = new TransportadoraStrategy();

        double valorCompra = 120.50;

        System.out.println("Valor frete Correios: R$ " + freteCorreios.calcularFrete(valorCompra));
        System.out.println("Valor frete FedEx: R$ " + freteFedex.calcularFrete(valorCompra));
        System.out.println("Valor frete Transportadora: R$ " + freteTransportadora.calcularFrete(valorCompra));
    }
}
