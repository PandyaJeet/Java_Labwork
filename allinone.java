/*
    DEFINITION:
    Master Question – Section A + Section B + Exception Handling + Multithreading

Part A: Accept two integers and display their division. Use a nested try-catch to handle ArithmeticException (division by zero).

Part B:

Create two user-defined exceptions: InvalidAmountException and InsufficientBalanceException.
Create a parent class BankAccount with variables accountNumber, accountHolderName and balance. Add inputAccount() to accept these values and displayAccount() to display them. Throw InvalidAmountException if the balance is negative.
Create a child class SavingsAccount using extends BankAccount. Add variables rate and interest. Add inputRate() to accept the rate, and throw InvalidAmountException if it is negative. Add calculateInterest() to calculate interest = (balance × rate × 1) / 100. Add displayInterest() to display the interest and the balance after interest.
Add synchronized methods deposit() and withdraw() in SavingsAccount. Throw InvalidAmountException if the amount is 0 or less. If the balance is too low, withdraw() must call wait() until a deposit comes, and deposit() must call notify(). If the balance is still too low, throw InsufficientBalanceException.
Create DepositThread by extending the Thread class. Create WithdrawTask by implementing the Runnable interface. Both must use the same SavingsAccount object. Give both threads names and priorities. Use sleep() and join().
In main(), handle InputMismatchException. Use throw, throws, multiple catch blocks and a finally block. After both threads finish, calculate the interest and display the final account details.

*/
import java.util.*;
import java.util.InputMismatchException;

class InvalidAmountException extends Exception{
    InvalidAmountException (String msg){
        super(msg);
    }
}
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException (String msg){
        super(msg);
    }
}
class BankAccount{
    int accountNumber;
    String accountHolderName;
    float balance;
    void inputAccount(int accountNumber,String accountHolderName,float balance) throws InvalidAmountException{
        if(balance<0) throw new InvalidAmountException("Balance cannot be negative");
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void displayAccount(){
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder Name : " + accountHolderName);
        System.out.println("Account Balance : " + balance);
    }
}
class SavingsAccount extends BankAccount{
    float rate, interest;
    void inputRate(float rate) throws InvalidAmountException{
        if(rate<0) throw new InvalidAmountException("Rate cannot be negative");
        this.rate = rate;
    }
    void calculateInterest(){
        interest = (balance * rate * 1) / 100;
    }
    void displayInterest(){
        System.out.println("Itnerest Would be " + interest);
        System.out.println("Balance after Interest : " + (balance + interest));
    }
    synchronized void deposit(float amt) throws InvalidAmountException{
            if (amt<=0){
                throw new InvalidAmountException("Amt Ochi che lya");
            }
            balance+=amt;
            notify();
    }
    //Add synchronized methods deposit() and withdraw() in SavingsAccount. 
    //Throw InvalidAmountException if the amount is 0 or less. If the balance is too low, withdraw() must call wait() until a deposit comes,
    //and deposit() must call notify(). If the balance is still too low, throw InsufficientBalanceException
    synchronized void withdraw(float amt) throws InsufficientBalanceException, InvalidAmountException, InterruptedException{
        if(amt>balance ) wait(3000);
        if(amt>balance ) throw new InsufficientBalanceException("ochu ke ");
        if(amt<=0 ) throw new InvalidAmountException("ochu ke ");
        balance-=amt;
    }
}
class DepositThread extends Thread{
    SavingsAccount acc;
    float amt;
    DepositThread(SavingsAccount acc,float amt){
        super("Depositor");
        this.acc = acc;
        this.amt = amt;
    }
    public void run(){
        try{
            sleep(1000);
            acc.deposit(amt);
            System.out.println(getName() + " deposited " + amt);
        }catch(InterruptedException e){
            System.out.println(getName() + " : " + e);
        }catch(InvalidAmountException e){
            System.out.println(getName() + " : " + e);
        }
    }
}
class WithdrawTask implements Runnable{
    SavingsAccount acc;
    float amt;
    WithdrawTask(SavingsAccount acc,float amt){
        this.acc = acc;
        this.amt = amt;
    }
    public void run(){
        String name = Thread.currentThread().getName();
        try{
            acc.withdraw(amt);
            System.out.println(name + " withdrew " + amt);
        }catch(InsufficientBalanceException e){
            System.out.println(name + " : " + e);
        }catch(InvalidAmountException e){
            System.out.println(name + " : " + e);
        }catch(InterruptedException e){
            System.out.println(name + " : " + e);
        }
    }
}
class allinone{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter First Number : ");
            int a = sc.nextInt();
            System.out.println("Enter Second Number : ");
            int b = sc.nextInt();
            try{
                System.out.println("Division : " + (a / b));
            }catch(ArithmeticException e){
                System.out.println("Cannot divide by zero : " + e);
            }
            SavingsAccount acc = new SavingsAccount();
            System.out.println("Enter Account Number : ");
            int accNo = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Account Holder Name : ");
            String accName = sc.nextLine();
            System.out.println("Enter Balance : ");
            float bal = sc.nextFloat();
            acc.inputAccount(accNo,accName,bal);
            System.out.println("Enter Rate : ");
            float rate = sc.nextFloat();
            acc.inputRate(rate);
            System.out.println("Enter Withdraw Amount : ");
            float wAmt = sc.nextFloat();
            System.out.println("Enter Deposit Amount : ");
            float dAmt = sc.nextFloat();

            DepositThread d = new DepositThread(acc,dAmt);
            Thread w = new Thread(new WithdrawTask(acc,wAmt),"Withdrawer");
            w.setPriority(Thread.MAX_PRIORITY);
            d.setPriority(Thread.MIN_PRIORITY);
            System.out.println(w.getName() + " Priority : " + w.getPriority());
            System.out.println(d.getName() + " Priority : " + d.getPriority());
            w.start();
            d.start();
            w.join();
            d.join();

            acc.calculateInterest();
            acc.displayAccount();
            acc.displayInterest();
        }catch(InputMismatchException e){
            System.out.println("Wrong Input : " + e);
        }catch(InvalidAmountException e){
            System.out.println("Invalid Amount : " + e);
        }catch(InterruptedException e){
            System.out.println("Interrupted : " + e);
        }finally{
            System.out.println("Program Over");
            sc.close();
        }
    }
}