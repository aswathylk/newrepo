package inheritance;

public class Class3 extends Class2
{
	double totalSalary;
	
	public void netSalary()
	{
		allowance();//ensure hra and pf are calculated
    totalSalary = basicPay + hra - pf - deduction + bonus;
       
}
}