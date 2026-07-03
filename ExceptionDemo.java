public class ExceptionDemo {

    // shows how finally always runs and what gets returned
    public static int risky(int x) {
        try {
            if (x == 0) {
                throw new ArithmeticException("cannot be zero");
            }
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("finally block always runs");
        }
    }

    public static void main(String[] args) throws InsufficientFundsException {
        System.out.println("risky(0) result: " + risky(0));
        System.out.println("risky(2) result: " + risky(2));

        BankAccount acc = new BankAccount(1000);
        try {
            acc.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Withdraw failed: " + e.getMessage());
        }
    }
}

/*
Checked vs unchecked (part c):
- Checked (InsufficientFundsException extends Exception) - compiler forces you to
  catch it or declare "throws". Used for expected problems like low balance.
- Unchecked (ArithmeticException extends RuntimeException) - no catch/declare
  needed. Usually means a programming bug (divide by zero, null pointer, etc).

risky(0) and risky(2) trace (parts a & b):
- risky(0): throws ArithmeticException -> caught -> prints "caught: cannot be
  zero" -> finally prints "finally block always runs" -> returns -1.
- risky(2): no exception -> return 10/2 = 5 is queued -> finally still runs and
  prints its message BEFORE the method actually returns -> returns 5.
- Key idea: finally runs even when there's a return in the try block, but it
  cannot change what gets returned unless finally itself has its own return.
*/
