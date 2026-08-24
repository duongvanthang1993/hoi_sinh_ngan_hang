class BankAccount {
    String ownerName;
    double balance;
    static double interRate = 0.05;
    static int totalAccounts = 0;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        totalAccounts++;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public static void updateInterstRate(double newRate) {
        interRate = newRate;
    }

}

public class MainBank {
    public static void main(String[] args) {
        System.out.println("kiem tra tai khoan");
        System.out.println(" so luong tai khoan ban dau" + BankAccount.totalAccounts);

        BankAccount acc1 = new BankAccount("alice");
        BankAccount acc2 = new BankAccount("Bob");
        BankAccount acc3 = new BankAccount("charlie");

        System.out.println("tong so tai khoan hien tai" + BankAccount.totalAccounts);

        System.out.println(" kiem tra so du doc lap");
        acc1.deposit(1000);
        acc2.deposit(500);

        System.out.println("tai khoan alice" + acc1.ownerName + "so du " + acc1.balance);
        System.out.println("tai khoan bob" + acc2.ownerName + "so du" + acc2.balance);
        System.out.println("tai khoan charlie" + acc3.ownerName + "so du" + acc3.balance);

        System.out.println("3 kiem tra cap nhat lai suat cung");
        System.out.println("lai suat ban dau" + BankAccount.interRate);
        BankAccount.updateInterstRate(0.06);

        System.out.println("lai suat  moi cua alice" + acc1.interRate);
        System.out.println("lai suat cua bob" + acc2.interRate);
        System.out.println("lai suat cua chảlie" + acc3.interRate);

    }

}