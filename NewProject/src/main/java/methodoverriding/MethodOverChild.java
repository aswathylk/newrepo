package methodoverriding;

public class MethodOverChild extends MethodOverParent
{
	public void display()
	{
		super.display();
		System.out.println("this is methodoverchild");
	}
public void sum(int a,int b)
{
	super.sum(4, 5);
	int c=a+b;
		System.out.println(c);
	
}
	public static void main(String[] args)
	{
		MethodOverChild obj=new MethodOverChild();
		obj.display();
		obj.sum(3, 4);// TODO Auto-generated method stub

	}

}
