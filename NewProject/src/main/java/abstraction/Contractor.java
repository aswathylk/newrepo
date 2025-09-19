package abstraction;

public class Contractor extends Employee

{
	double paymentperhour;
	double workinghour;
	Contractor(double paymentperhour,double workinghour)
	{
		this.paymentperhour=paymentperhour;
		this.workinghour=workinghour;
	}

	@Override
public	double calculateSalary()
	{
		return paymentperhour*workinghour;
	   
		
		
		// TODO Auto-generated method stub
		
	}
	
}
