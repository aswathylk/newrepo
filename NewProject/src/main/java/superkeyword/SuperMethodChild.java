package superkeyword;

public class SuperMethodChild extends SuperParent
{
public void show()
{
	this.show1();
	super.display();
	System.out.println("this is the child");
	System.out.println(super.mul(4, 3));
}
public void show1()
{

	System.out.println("hi");
}
	public static void main(String[] args)
	{
	SuperMethodChild obj=new SuperMethodChild();
	obj.show();
	//obj.display();// TODO Auto-generated method stub

	}

}
