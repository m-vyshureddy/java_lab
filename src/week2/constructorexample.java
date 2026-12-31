package week2;

class Bank{
    int acctNo;
    int ifsCode;
    int amount;

    public Bank(){
    }

    void deposit(int amount){
        this.amount = amount;
    }

    void bankBalance() {
        System.out.println(amount);
    }
}

public class constructorexample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.bankBalance();


    }
}

