package methodoverriding;

public class MethodChild extends MethodParent
{

	@Override
	public void display()
	{
		super.display();
		System.out.println("this is child");
	}

	public static void main(String[] args)
	{
		MethodChild obj=new MethodChild();
		obj.display();


	}

}
