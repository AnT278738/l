public class BankAccount {
    private String owner;
    private Double balance;
    private String accountNumber;

    private static int totalAccounts = 0;
    private static String bankName;

    static {
        bankName = "Java Bank";
        System.out.println("Bank system initialized");
    }

        {
            totalAccounts++;
            System.out.println("Creating account #" + totalAccounts);
        }

    public BankAccount(String owner, double initialBalance) {
        this.owner=owner;
        this.balance = initialBalance;
        accountNumber = "AC_" + totalAccounts;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма должна быть положительной");
        } else {
            balance -= amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: not enough money");
        } else {
            balance -= amount;
        }
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public String toString() {
        return String.format("[%s] %s: %.2f руб.", owner, accountNumber, balance);
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Алиса", 1000);
        BankAccount a2 = new BankAccount("Борис", 500);

        System.out.println(a1);
        System.out.println(a2);

        a1.deposit(500);
        System.out.println("После пополнения: " + a1);

        a1.withdraw(200);
        System.out.println("После снятия: " + a1);

        a1.withdraw(5000);

        a2.deposit(-100);

        System.out.println("Всего счетов: " + BankAccount.getTotalAccounts());
    }
}
