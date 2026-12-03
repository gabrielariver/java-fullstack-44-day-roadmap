
public class PagoEfectivo implements ProcesadorPago {

    // INTERFACE IMPLEMENTATION:
    // Provides the specific behavior for cash payments.

    // POLYMORPHISM:
    // This implementation is executed when the actual
    // payment processor is a PagoEfectivo object.
    @Override
    public void procesarPago(double monto) {
        System.out.println(
            "Procesando pago en efectivo por un monto de: " + monto
        );
    }
}
