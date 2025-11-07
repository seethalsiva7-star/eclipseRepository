package TaskJAVA;
abstract class BankAccount{
	abstract public  void deposit();
	public void Withdraw() {
		System.out.println("50000");
	}
		
	}
class SavingAccount extends BankAccount{

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("6000");
		
	}
	
}
class currentAccount extends BankAccount{

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("3000");
		
	}
	
}



public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		currentAccount ob=new currentAccount();
		ob.deposit();
		ob.Withdraw();

	}

}
