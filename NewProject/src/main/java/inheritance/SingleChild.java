package inheritance;

public class SingleChild extends SingleParent
{
	public void display(int a)
	{
		System.out.println(a);
	}

	public static void main(String[] args)
	
	{
	SingleChild obj=new SingleChild();	
			obj.display(5);
			obj.sum(4, 5);
			obj.difference(5,3);
			SingleParent obj1=new SingleParent();
			obj1.difference(5,4);
			obj1.sum(5, 3);
			
		// TODO Auto-generated method stub

	}

}
