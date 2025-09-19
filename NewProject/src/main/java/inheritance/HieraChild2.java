package inheritance;

public class HieraChild2 extends HieraParent
{
public void difference(int a,int b)
{
	int c=a-b;
	System.out.println(c);
}
	public static void main(String[] args) 
{
	HieraChild2 obj1=new HieraChild2();
	obj1.difference(4, 3);
	obj1.display(6);
	System.out.println(obj1.a);
		// TODO Auto-generated method stub

	}

}
