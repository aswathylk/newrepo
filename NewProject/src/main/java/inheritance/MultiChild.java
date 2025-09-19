package inheritance;

public class MultiChild extends Multiinter 
{
	public void difference(int a,int b)
	{
		int c=a-b;
		System.out.println(c);
	}
	

	public static void main(String args[])
	{
MultiChild obj=new MultiChild();
obj.difference(5, 4);
obj.display(5);
obj.sum(6, 4);
}
	
	
}
