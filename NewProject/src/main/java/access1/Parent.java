package access1;

import accesspecifier.AccessSpecifier;

public class Parent extends AccessSpecifier
{

	public static void main(String[] args) 
	{
		Parent obj2=new Parent();
		
		
		obj2.publicmethod();
		obj2.protectedmethod();// protected only access through child class
		
		AccessSpecifier obj=new AccessSpecifier();
		obj.publicmethod();
		//obj.protected()//protect cannot be used through parent class 
		

	}

}
