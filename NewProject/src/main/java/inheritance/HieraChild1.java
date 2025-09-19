package inheritance;

public class HieraChild1 extends HieraParent
{
public void sum(int a,int b)
{
	int c=a+b;
	System.out.println(c);
}
	public static void main(String[] args)
	{
		HieraChild1 obj=new HieraChild1();
				obj.sum(5, 4);
		obj.display(8);
		System.out.println(obj.a);

	}

}
