package labprograms.bankaccount03;
class bankaccount {
    private String accountholder;
    private double balance;
    //constructor
    bankaccount(String name, double balance) {
        this.accountholder = name;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }
    //getter for balance
    public double getBalance() {
        return balance;

    }
    //setter for balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("balance cannot be negative");
        }
    }
    //display account details
    void display() {
        System.out.println("account holder: " + accountholder);
        System.out.println("balance: " + balance);
    }
}
public class bankaccountExample {
    public  static void main(String[] args) {
        bankaccount b = new bankaccount("vyshu", 5000);
        b.setBalance(3000);
        System.out.println("test 1: " + b.getBalance());
        b.setBalance(-2000);
        System.out.println("Test2:" + b.getBalance());

        b.setBalance(0);
        System.out.println("Test3:" + b.getBalance());

        b.display();
    }
}


