package superkeyword;

public class SuperConstructorChild extends SuperConstructorParent 
{
	public SuperConstructorChild()
	{
		super(2);
	
		System.out.println("This is the Child constructor");
	}
	public SuperConstructorChild(int a,int b)
	{
		//super();
		int c=a+b;
		System.out.println(c);
	}
	

	public static void main(String[] args)
	{
		SuperConstructorChild obj= new SuperConstructorChild(); 
		SuperConstructorChild obj1=new SuperConstructorChild(2,5);
		// TODO SuperConstructorChilAuto-generated method stub

	}

}
