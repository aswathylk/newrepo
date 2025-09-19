package superkeyword;

public class SuperChild extends SuperVariable
{
String colour="green";
public void display()
{
	System.out.println(super.colour);
}
	public static void main(String[] args) 
	{
		SuperChild obj=new SuperChild();
		System.out.println(obj.colour);// TODO Auto-generated method stub
obj.display();
	}

}
