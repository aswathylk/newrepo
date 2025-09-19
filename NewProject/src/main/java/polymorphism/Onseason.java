package polymorphism;

public class Onseason extends Offseason
{
	public void discount(double amount)
	{
		double discount=amount*0.40;
		System.out.println("the final amount of on season after discount is" +(amount-discount));
	}

	public static void main(String[] args)
	{
		Onseason obj=new Onseason();
		obj.discount(1000);
		Offseason obj1=new Offseason();
		obj1.discount(500);
	}
}
	

	


