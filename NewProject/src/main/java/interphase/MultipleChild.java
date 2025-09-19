package interphase;

public class MultipleChild implements MultipleParent1,MultipleParent2
{

	public static void main(String[] args)
	{
	MultipleChild obj=new MultipleChild();
	obj.display();
	obj.sum();// TODO Auto-generated method stub

	}

	@Override
	public void sum()
	{
		int a=2;
		int b=3;
		int c=a+b;
		System.out.println(c);// TODO Auto-generated method stub
		
	}

	@Override
	public void display() 
	{
		System.out.println("hai");// TODO Auto-generated method stub
		
	}

}
