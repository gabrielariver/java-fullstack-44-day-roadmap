
public class PaymentSystem {

    // COMPOSITION:
    // PaymentSystem HAS-A ProcesadorPago.
    // The payment processor is part of the system's state.
    private ProcesadorPago procesadorPago;

    public static void main(String[] args) {

        // ABSTRACTION:
        // We use the ProcesadorPago interface as the reference type
        // instead of depending directly on concrete implementations.
        ProcesadorPago pagoTarjeta = new PagoTarjeta();
        ProcesadorPago pagoEfectivo = new PagoEfectivo();

        // COMPOSITION AND DEPENDENCY INJECTION:
        // The payment processor is provided through the constructor.
        PaymentSystem sistemaPago = new PaymentSystem(pagoTarjeta);

        // POLYMORPHISM:
        // The same method call executes the behavior of PagoTarjeta.
        sistemaPago.realizarPago(150.0);

        // COMPOSITION:
        // Create a new PaymentSystem using a different processor.
        sistemaPago = new PaymentSystem(pagoEfectivo);

        // POLYMORPHISM:
        // The same method call now executes the behavior of PagoEfectivo.
        sistemaPago.realizarPago(75.0);
    }

    // DEPENDENCY INJECTION:
    // Receive a payment processor through the constructor.
    public PaymentSystem(ProcesadorPago procesadorPago) {
        this.procesadorPago = procesadorPago;
    }

    // DELEGATION:
    // PaymentSystem delegates payment processing to the
    // object implementing the ProcesadorPago interface.
    public void realizarPago(double monto) {
        procesadorPago.procesarPago(monto);
    }
}
