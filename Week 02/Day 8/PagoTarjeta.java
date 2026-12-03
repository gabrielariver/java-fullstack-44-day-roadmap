
public class PagoTarjeta implements ProcesadorPago {

    // INTERFACE IMPLEMENTATION:
    // Provides the specific behavior for card payments.

    // POLYMORPHISM:
    // This implementation is executed when the actual
    // payment processor is a PagoTarjeta object.
    @Override
    public void procesarPago(double monto) {
        System.out.println(
            "Procesando pago con tarjeta por un monto de: " + monto
        );
    }
}
