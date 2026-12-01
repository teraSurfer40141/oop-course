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

@Test
void overdueLoan (){
    OverdueNotifier notifier = new OverdueNotifier();
    OverdueNotifier.Loan loan = new OverdueNotifier.Loan("The Night Climbers of Cambridge", "John Fisher", LocalDate.of(2026, 11, 11));
    assertTrue(notifier.name(loan).equals("John Fisher"));
    assertTrue(notifier.title(loan).equals("The Night Climbers of Cambridge"));  
    assertTrue(notifier.check(loan, LocalDate.of(2026, 11, 12)));)
}
@Today
void dueToday (){
    OverdueNotifier notifier = new OverdueNotifier();
    OverdueNotifier.Loan loan = new OverdueNotifier.Loan("Maurice", "E.M. Forster", LocalDate.now());
    assertFalse(notifier.check(loan, LocalDate.now()));)
}

