package interphase;

public class Child implements Parent
{

	public static void main(String[] args)
{
	Child obj=new Child();
	obj.sum();// TODO Auto-generated method stub
obj.display();
Parent.show();
	}

	@Override
	public void sum()
	{
		int c=a+b;
		System.out.println(c);// TODO Auto-generated method stub
		
	}

}
