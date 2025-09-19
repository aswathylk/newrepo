package inheritance;

public class Class4 extends Class3
{
	 public void display()
	 {
		 netSalary();//ensure totalsalary
		 System.out.println("--------- Salary Slip ---------");
	        System.out.println("Basic Pay      : ₹" + basicPay);
	        System.out.println("Deduction      : ₹" + deduction);
	        System.out.println("HRA (5%)       : ₹" + hra);
	        System.out.println("PF (20%)       : ₹" + pf);
	        System.out.println("Bonus          : ₹" + bonus);
	       System.out.println("the total salary in hand"+totalSalary);
	      
	 }

	public static void main(String args[])
	{
		Class4 obj=new Class4();
		obj.display();

	
		
		
	}

}
