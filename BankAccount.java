public class BankAccount {
    // Atribut private untuk keamanan data
    private String accountNumber;
    private String ownerName;
    private double balance;

    // Constructor dengan 2 input, balance otomatis set ke 0.0
    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    // Getter hanya untuk ownerName dan balance
    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Method aksi: Deposit (Menabung)
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Jumlah deposit harus lebih dari 0!");
        } else {
            balance += amount;
            System.out.println("Berhasil deposit: Rp" + amount);
        }
    }

    // Method aksi: Withdraw (Tarik Tunai)
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: Saldo tidak cukup untuk melakukan penarikan!");
        } else if (amount <= 0) {
            System.out.println("Error: Jumlah penarikan tidak valid!");
        } else {
            balance -= amount;
            System.out.println("Berhasil tarik tunai: Rp" + amount);
        }
    }
}