package accesspecifier;

public class AccessSpecifier 
{
public void publicmethod()
{
	System.out.println("this is the public method");
}
private void privatemethod()
{
	System.out.println("this is the private method");
}
void defaultmethod()
{
	System.out.println("this is the default method");
}
protected void protectedmethod()
{
	System.out.println("this is the protected method");
}
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
AccessSpecifier obj=new AccessSpecifier();
obj.publicmethod();
obj.privatemethod();
obj.defaultmethod();
obj.protectedmethod();
	}

}
