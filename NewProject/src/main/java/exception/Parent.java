package exception;

public class Parent {

	public static void main(String[] args)
	{
		try
		{
	
		int a=5;
		int b=0;
		int c=a/b;
		// arithmetic exception
		System.out.println(c);
		}
		catch(ArithmeticException ae)
		{
			System.out.println("exception handled");
		}
		finally
		{
			System.out.println("exit code");
		}
		try
		{
		
		int array[]= {1,2,3,4};
		for(int i=0;i<5;i++)
		{
			System.out.println(array[i]);
		
		}
		}
		catch(ArrayIndexOutOfBoundsException a )
		{
			System.out.println("exception solved");
		}
		finally
		{
			System.out.println("exit");
		}
	
/*String a=null;//null is akeyword in java
System.out.println(a.length());//nullpoint exeption*/
	

}



	}


