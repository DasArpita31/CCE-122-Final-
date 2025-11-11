class BankAccount{
    double balance;
    BankAccount(double balance){
        this.balance=balance;
    }
    void display(){
        System.out.println("Current banalce: $"+balance);
    }
    void deposit(double amount){
        balance +=amount;
        System.out.println("Deposited: $"+amount);
    }
        
    void withdraw(double amount){
        balance -=amount;
        System.out.println("Withdraw: $"+amount);
    }
}
class SavingsAccount extends BankAccount{
    SavingsAccount(double balance){
        super(balance);
    }
    @Override
    void withdraw(double amount){
        if(balance-amount<100){
            System.out.println("Withdrawal denied: Balance cannot fall below $100");
        }
        else{
            balance-=amount;
            System.out.println("Withdraw: $"+amount);
        }
    }
}
public class Inheritance5 {
    public static void main(String[] args) {
       
       SavingsAccount s = new SavingsAccount(500);
       s.display();
       s.deposit(200.0);
       s.display();
       s.withdraw(550.0);
       s.display();
       s.withdraw(150.0);
       s.display();


    }
}
