package aggregation;

public class Address 
{
String address;
Student ref;
public Address(String address,Student ref)
{
	this.address=address;
	this.ref=ref;
}
public void display()
{
	System.out.println("the student name is");
	System.out.println(ref.name);
	System.out.println("the rollnumber is");
	System.out.println(ref.rollnumber);
	System.out.println("the address is" +" "+ address);
	
}
	public static void main(String[] args)
	{
	Student obj=new Student("achu",14);
	Address obj1=new Address("Sankaramandir,kazhakuttom,tvm",obj);
	obj1.display();

	}

}
