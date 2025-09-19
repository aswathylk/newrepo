package accesspecifier;

public class Specifier2 extends AccessSpecifier
{

	public static void main(String[] args)
	{
	Specifier2 obj2=new Specifier2();
	obj2.publicmethod();
	obj2.protectedmethod();
	obj2.defaultmethod();
	//obj2.privatemethod();//cannot access private method because access only with in the class

	}

}
