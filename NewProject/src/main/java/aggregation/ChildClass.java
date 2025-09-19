package aggregation;

public class ChildClass
{
String subject;
int total;
ParentClass ref;
public ChildClass(String subject,int total,ParentClass ref)
{
	this.subject=subject;
	this.total=total;
	this.ref=ref;
}

public void display()
{
	System.out.println("the subject is" +subject);
	System.out.println("the total is " +total);
	System.out.println(ref.name+ref.mark);
}
	public static void main(String[] args)
	{
		ParentClass obj1= new ParentClass("achu",50);
		ChildClass obj=new ChildClass("maths",100,obj1);
		obj.display();

	}

}
