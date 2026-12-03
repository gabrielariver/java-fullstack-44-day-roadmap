
public interface ProcesadorPago {

    // ABSTRACTION:
    // Defines WHAT a payment processor must do,
    // without specifying HOW the payment is processed.
    void procesarPago(double monto);
}
