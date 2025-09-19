package abstraction;

public class FulltimeEmployee extends Employee
{
	double paymentperhour;
	FulltimeEmployee( double paymentperhour)
	{
		
 
		this.paymentperhour=paymentperhour;
	}
	@Override
	public double calculateSalary()
	{

		return paymentperhour*8; // TODO Auto-generated method stub
		
	}
	public static void main(String[] args)
	{
		FulltimeEmployee obj=new FulltimeEmployee(1000);
		System.out.println("fulltime employee salary is" +obj.calculateSalary());
	Contractor obj1=new Contractor(500,4);
	System.out.println("the contractor salary is" +obj1.calculateSalary());// TODO Auto-generated method stub

	}

}
