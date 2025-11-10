package Module2;

import Module1.Transaction;
import java.time.temporal.ChronoUnit;

public class DefaultFineCalculator implements FineCalculator {
    private static final double FINE_PER_DAY = 2.0;
    private static final int ALLOWED_DAYS = 14;

    @Override
    public double calculateFine(Transaction t) throws FineCalculatorException {
        if (t.getReturnDate() == null)
            throw new FineCalculatorException("Book not yet returned!");

        long daysBetween = ChronoUnit.DAYS.between(t.getIssueDate(), t.getReturnDate());
        long lateDays = daysBetween - ALLOWED_DAYS;

        return lateDays > 0 ? lateDays * FINE_PER_DAY : 0;
    }
}

