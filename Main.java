public class Main {
    public static void main(String[] args) {
        // Membuat objek akun baru
        BankAccount akunSaya = new BankAccount("123456789", "Budi Santoso");

        System.out.println("--- Tes Akun: " + akunSaya.getOwnerName() + " ---");

        // 1. Coba deposit nilai positif
        System.out.println("Mencoba deposit Rp500.000...");
        akunSaya.deposit(500000);
        System.out.println("Saldo saat ini: Rp" + akunSaya.getBalance());
        System.out.println();

        // 2. Coba deposit nilai minus (Harus Error)
        System.out.println("Mencoba deposit Rp -50.000...");
        akunSaya.deposit(-50000);
        System.out.println();

        // 3. Coba tarik tunai melebihi saldo (Harus Error)
        System.out.println("Mencoba tarik tunai Rp700.000...");
        akunSaya.withdraw(700000);
        System.out.println();

        // 4. Coba tarik tunai yang valid
        System.out.println("Mencoba tarik tunai Rp200.000...");
        akunSaya.withdraw(200000);
        
        // Final check saldo
        System.out.println("Saldo Akhir: Rp" + akunSaya.getBalance());
    }
}