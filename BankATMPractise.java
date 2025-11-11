import java.util.*;

class Account{
    private String accountNUmber;
    private String accountHolder;
    private double balance;
    public Account(String accountNUmber, String accountHolder, double balance) {
        this.accountNUmber = accountNUmber;
        this.accountHolder = accountHolder;
        if(balance<=0){
            System.out.println("Initial balance must be greater than 0.Setting balance to 100.");
            this.balance=100;
        }else{
        this.balance = balance;
        }
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited: "+amount);
        }
        else{
            System.out.println("deposit amount must be positive!");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && balance-amount>0){
            balance-=amount;
            System.out.println("Withdrawn: "+amount);
        }
        else{
            System.out.println("Invalid withdrawal.Balance cannot be zero or negative.");
        }
    }

    public String getAccountNumber() {
        return accountNUmber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }
    public void display(){
        System.out.println("Account no:"+accountNUmber+"Account Holder:"+accountHolder+"Balance"+balance);
    }
}

class Bank{
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc){
        accounts.add(acc);
        System.out.println("Account added successfully!");
    }

    public void removeAccount(String accNo){
        Account toRemove = findAccount(accNo);
        if(toRemove!=null){
            accounts.remove(toRemove);
            System.out.println("Account removed successfully!");
        }
        else{
            System.out.println("Account not found!");
        }
    }

    private Account findAccount(String accNo){
        for(Account acc:accounts){
            if(acc.getAccountNumber().equals(accNo))
                return acc;
        }
        return null;
    }

    public void deposit(String accNo,double amount){
        Account acc=findAccount(accNo);
        if(acc!=null)
        acc.deposit(amount);
        else
        System.out.println("Account not found");
    }

    public void withdraw(String accNo,double amount){
        Account acc = findAccount(accNo);
        if(acc!=null)
        acc.deposit(amount);
        else
        System.out.println("Account not found");
    }

    public void displayAll(){
        for(Account acc:accounts){
            acc.display();
        }
    }
}
public class BankATMPractise {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

        do{
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Add Account");
            System.out.println("2. Remove Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            
            switch(choice){
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = input.next();
                    System.out.print("Enter Account Holder Name: ");
                    String name = input.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = input.nextDouble();
                    bank.addAccount(new Account(accNo, name, bal));
                    break;

                case 2:
                    System.out.print("Enter Account Number to Remove: ");
                    String remAcc = input.next();
                    bank.removeAccount(remAcc);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String depAcc = input.next();
                    System.out.print("Enter Amount to Deposit: ");
                    double depAmt = input.nextDouble();
                    bank.deposit(depAcc, depAmt);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAcc = input.next();
                    System.out.print("Enter Amount to Withdraw: ");
                    double wAmt = input.nextDouble();
                    bank.withdraw(wAcc, wAmt);
                    break;

                case 5:
                    bank.displayAll();
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 6);

        input.close();
    }
}
