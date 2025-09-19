package interphase;

public class Child1 implements Parent1
{

	public static void main(String[] args)
	{
		Parent1 obj=new Child1();
		obj.show();// TODO Auto-generated method stub

	}

	@Override
	public void show() 
	{
		System.out.println("this is the abstract ");// TODO Auto-generated method stub
		
	}

}
