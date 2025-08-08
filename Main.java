package oops;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", "ABC", 5000);
        ATM atm = new ATM(account);
        atm.start();
    }
}
