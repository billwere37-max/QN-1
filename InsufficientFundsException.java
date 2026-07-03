// checked exception - compiler forces callers to catch it or declare it with throws
// used for an EXPECTED business problem (not a coding bug)
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
