package Atmproject;

public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double accountBalance;
    private  int  pin;

    public Account(int number, String name, double balance, int pin) {
        this.accountNumber = number;
        this.accountHolderName = name;
        this.accountBalance = balance;
        this.pin = pin; // Saving the secret
    }
    
    public boolean validatePin(int enteredPin) {
        if (enteredPin == this.pin) {
            return true;
        } else {
            return false;
        }
    }
     public String getName(){
        return this.accountHolderName;
     }
     public double getBalance(){
        return this.accountBalance;
     }
     public void checkBalance(int accountInfo){
            if (accountInfo!= this.accountNumber) {
                System.out.println(" Account not found!  ,\n Please Enter correct Account Number");
            }else{
                System.out.println("Your Current Account balance "+this.accountBalance);
            }
     }
     public void depositMoney(double deposit){
        if (deposit<0) {
            System.out.println("The Amount should not be Zero.");
        }else{
            this.accountBalance +=deposit;
            System.out.println("Money Deposite Sucessfully.");
        }
    }
     public void widrawMoney(double amount , int pin){
        if (validatePin(pin)) {
            if (amount <= 0) {
                System.out.println("Amount should not be Zero.");
            } else if (amount <= this.accountBalance) {
                this.accountBalance -= amount;
                System.out.println("Cash widraw Sucessfully.");
            } else {
                System.out.println("insuficient account balance.");
            }
        }else{
            System.out.println("Enter valid Pin.");
        }
        
    }

}
