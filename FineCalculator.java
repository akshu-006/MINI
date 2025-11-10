package Module2;

import Module1.Transaction;

public interface FineCalculator {
    double calculateFine(Transaction t) throws FineCalculatorException;
}
