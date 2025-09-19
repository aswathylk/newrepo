package encapsulation;

public class UserClass
{

	public static void main(String[] args)
	{
		
		 BankClass obj = new BankClass();

	       obj.setPin(1234);
	       System.out.println(obj.getPin());
	  obj.withdraw(500);
	}
}


	     
