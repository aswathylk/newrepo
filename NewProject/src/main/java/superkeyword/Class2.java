package superkeyword;

public class Class2 extends Class1
{
	public void divisibility(int c)
	{
super.sum(4, 3);
	if(c%10==0)
	{
		
		System.out.println("the result is divisible by 10");
	}
	else
	{
		System.out.println("not divisible");
	}
	}
	
	public static void main(String[] args) 
	{
		Class1 obj2=new Class1();
		System.out.println("the addition result is" +obj2.sum(3, 4));
		Class2 obj=new Class2();
		obj.divisibility(100);
		

	}

}
