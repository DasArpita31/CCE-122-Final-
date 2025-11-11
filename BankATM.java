import java.util.ArrayList;
import java.util.*;



class Account {
    private String name;
    private int AccNo;
    private double balance;

    Account(String name, int AccNo, double balance) {
        this.name = name;
        this.AccNo = AccNo;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getAccNo() {
        return AccNo;
    }

    public double getBalance() {
        return balance ;
    }

    public void deposite(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposite amout" + amount);
        } else {
            System.out.println("Not valid amount ");
        }
    }

    public void withdrow(double amount) {
        if (amount > 0 && balance - amount > 0) {
            balance -= amount;
            System.out.println("Withdrow  amount" + amount);
        } else {
            System.out.println("Not valid amount ");
        }

    }

    public void displayInfo() {
        System.out.println("Name:" + name);
        System.out.println("Acc NO" + AccNo);
        System.out.println("Balance " + balance);
    }

}

class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addAccount() {
        System.out.println("Input name ");
        String name = sc.next();
        System.out.println("Account No");
        int AccNo = sc.nextInt();
        System.out.println("Input balance :");
        double balance = sc.nextDouble();
        accounts.add(new Account(name, AccNo, balance));
        System.out.println("Accout Creat Success");

    }
    public Account findAccound(int AccNo){
        for (Account acc: accounts){
            if (acc.getAccNo()==AccNo){
                return acc;
            }
        }
        return null;
    }
    public void Deposite(){
        System.out.println("Inter account number :");
        int accNO=sc.nextInt();
        Account acc=findAccound(accNO);
        if (acc!=null){
            System.out.println("Enter amount :");
            double amount =sc.nextDouble();
            acc.deposite(amount);
        }

    }

    public void atmMeanu (){
        int choice;
        do{
            System.out.println("1.Add Account");
            System.out.println("2.Deposite");
            System.out.println("3.Withdraw");
            System.out.println("4.Show all");


            choice =sc.nextInt();
            switch (choice) {
                case 1:
                    addAccount();
                    break;
                case 2:
                    Deposite();
                    break;
            
                default:
                    System.out.println("Invaild ");
                    break;
            
            }
            

        }
        while(choice!=6);
    }
}

public class BankATM {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.atmMeanu();
    }

}