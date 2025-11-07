package TaskJAVA;
class Bank_Account {
    
    private String account_Number;
    private double balance;

    
    public String getAccount_Number() {
        return account_Number;
    }

   
    public void setAccount_Number(String account_Number) {
        this.account_Number = account_Number;
    }

  
    public double getBalance() {
        return balance;
    }

 
    public void setBalance(double balance) {
        this.balance = balance;
    }
}


public class BankTask3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank_Account account = new Bank_Account();

        
        account.setAccount_Number("ACC12345");
        account.setBalance(50000.75);

       
        System.out.println("Account Number: " + account.getAccount_Number());
        System.out.println("Account Balance: ₹" + account.getBalance());

	}

}
