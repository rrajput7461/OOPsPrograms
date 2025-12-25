import java.util.Scanner;

public class AccountTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account1 = new Account(1000.0);

        System.out.println("Initial Balance: " + account1.getBalance());

        System.out.print("Enter amount to debit: ");
        double debitAmount = sc.nextDouble();

        account1.debit(debitAmount);

        System.out.println("Balance after debit: " + account1.getBalance());

        sc.close();
    }
}
