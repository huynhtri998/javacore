public class BankAccount {
    private int accountNumber;
    private int balance;

    BankAccount(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void withdraw(int amount) {
        int a =  amount > balance ? balance -= amount : balance;
    }

    public void checkBalance() {
        System.out.println("Current balance is " + balance);
    }
}
