package bg.tues.goldenspot.domain.loan;

public class LoanAlreadyReturnedException extends RuntimeException {

    public LoanAlreadyReturnedException() {
        super("This loan is already returned");
    }
}
