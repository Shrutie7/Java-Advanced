package Collection.OOPS.coreJava;

public class Test {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setAccountNo(34234);
        bankAccount.deposit(-10);
        bankAccount.withdraw(100);
        bankAccount.deposit(100);
        bankAccount.withdraw(10);
        System.out.println(bankAccount.getBalance());
    }
}
