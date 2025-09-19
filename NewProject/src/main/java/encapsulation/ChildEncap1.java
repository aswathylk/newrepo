package encapsulation;

public class ChildEncap1 {

	public static void main(String[] args)
{
		// TODO Auto-generated method stub
ParentEncap1 obj=new ParentEncap1();
obj.setAge(34);
obj.setName("achu");
obj.setNumber(45);
System.out.println(obj.getNumber());
System.out.println(obj.getAge());
System.out.println(obj.getName());
	}

}
