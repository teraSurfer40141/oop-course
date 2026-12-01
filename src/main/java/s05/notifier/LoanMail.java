interface sent {
    public String name(Loan loan) {};
    boolean check(Loan loan, LocalDate Today);
}

public class OverdueNotifier implements sent{
    public record Loan(String title, String borrower, LocalDate due) {}
    // Emails the borrower if the loan is overdue on the given day
    public String name(Loan loan) {
        return loan.borrower();
    }
    public String title(Loan loan) {
        return loan.title();
    }
    public boolean check(Loan loan, LocalDate today) {
        if (today.isAfter(loan.due())) {
            SmtpMailer mailer = new SmtpMailer("smtp.example.ac.uk");
            mailer.send(this.name(loan), "Overdue: " + this.title(loan));
            return true;
        }
        return false;
    }
}