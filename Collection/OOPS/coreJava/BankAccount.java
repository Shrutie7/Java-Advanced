package Collection.OOPS.coreJava;

public class BankAccount {

    private double AccountNo;

    private double balance;

    private int creditScore;

    //public getter and setter anyone can access but we want only class which extends BankAccount class should be able to access this field so MAKE IT PROTECTED
    protected int getCreditScore(){
        return creditScore;
    }

    protected void setCreditScore(int creditScore){
        this.creditScore = creditScore;
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited: "+amount);
        }else{
            System.out.println("Invalid Deposit amount");
        }
    }

    public void withdraw(double amount){
        if(amount>0&&balance>=amount){
            balance-=amount;
            System.out.println("withdrew: "+amount);
        }else{
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    public double getAccountNo(){return AccountNo;}

    public void setAccountNo(double accountNo){AccountNo = accountNo;}

    public double getBalance() {
        return balance;
    }
    //no need of set balancer
}
