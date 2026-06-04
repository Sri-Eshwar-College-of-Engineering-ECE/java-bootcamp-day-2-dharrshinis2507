public class BankAccount
{
    int balance = 10000; 

    void deposit()
    {
        int depositAmount = 2000; 
        System.out.println("Current Balance: " + balance);

        balance = balance + depositAmount;

        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("Updated Balance: " + balance);
    }

    public static void main(String[] args)
    {
        BankAccount account = new BankAccount();

        account.deposit();
    }
}