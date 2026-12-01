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
    LocalDate String date(Loan loan) {
        return loan.due();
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
    OverdueNotifier notifier = mock(OverdueNotifier.class);
    OverdueNotifier.Loan loan = mock(OverdueNotifier.Loan.class);
    when(notifier.name(loan)).thenReturn("John Fisher");
    when(notifier.title(loan)).thenReturn("The Night Climbers of Cambridge");
    when(notifier.due(loan)).thenReturn(LocalDate.of(2026, 11, 11));
    assertTrue(notifier.name(loan).equals("John Fisher"));
    assertTrue(notifier.title(loan).equals("The Night Climbers of Cambridge"));  
    assertTrue(notifier.check(loan, LocalDate.of(2026, 11, 12)));)
}
@Test
void dueToday (){
    OverdueNotifier notifier = mock(OverdueNotifier.class);
    OverdueNotifier.Loan loan = mock(OverdueNotifier.Loan.class);
    when(notifier.name(loan)).thenReturn("John Fisher");
    when(notifier.title(loan)).thenReturn("The Night Climbers of Cambridge");
    when(notifier.due(loan)).thenReturn(LocalDate.now());
    assertFalse(notifier.check(loan, LocalDate.now()));
}

