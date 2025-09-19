package abstraction;

public class Child1 extends Abstract1
{
	public void show()
	{
		System.out.println("hai");
	}

	public static void main(String[] args) 
	{
		Child1 obj2= new Child1();
		obj2.show();
		//obj2.sum();//also write this
//Abstract1 obj=new Abstract1();//we cannot create object
		Abstract1 obj=new Child1();
		obj.sum();
		obj.display();
		//obj.show()//we cannot access child class property by parentclass reference
	}

	@Override
	public void sum()
{
		// TODO Auto-generated method stub
		int a=2;
		int b=2;
		int c=a+b;
		System.out.println(c);
	}

}
