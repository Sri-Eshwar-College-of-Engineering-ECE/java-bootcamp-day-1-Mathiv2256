
public class BankAccount {

    int balance = 90000;

    public void deposit() {
        int depositAmount = 5000;
        int updatedBalance = balance + depositAmount;

        System.out.println("Current Balance : " + balance);
        System.out.println("Deposited Amount : " + depositAmount);
        System.out.println("Updated Balance : " + updatedBalance);
    }

    public static void main(String[] args) {
        BankAccount bankaccount = new BankAccount();
        bankaccount.deposit();
    }
}