package abstraction;

public class ChildAbstract extends ParentAbstract
{

	public static void main(String[] args) {
		ChildAbstract obj=new ChildAbstract();
obj.sum();
obj.diff();
	}

	@Override
	public void sum()
	{
		int a=5;
		int b=3;
		int c=a+b;
		System.out.println(c);
		
	}

	@Override
	public void diff() 
	{
		int a=10;
		int b=5;
		int c=a-b;
		System.out.println(c);// TODO Auto-generated method stub
		
	}
	

}
