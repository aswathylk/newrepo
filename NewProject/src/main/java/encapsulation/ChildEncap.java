package encapsulation;

public class ChildEncap 
{

	public static void main(String[] args)
	{
	
ParentEncap obj=new ParentEncap();
obj.setAge(40);
obj.setName("anu");
System.out.println(obj.getName());
System.out.println(obj.getAge());
		
	}

}
