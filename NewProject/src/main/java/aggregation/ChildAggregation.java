package aggregation;

public class ChildAggregation 
{
	String a;
	int b;
	ParentAggregation ref;
	public ChildAggregation (String a,int b,ParentAggregation ref)
	{
		this.a=a;
		this.b=b;
		this.ref=ref;
		
	}
	public void display()
	{
		System.out.println("the string is" +a);
		System.out.println("the int is" +b);
		System.out.println(ref.c+ref.d);
	}

	public static void main(String[] args)
	{
		ParentAggregation obj1=new ParentAggregation("hi",56);
		ChildAggregation obj=new ChildAggregation ("achu",45,obj1);
	   obj.display();
		// TODO Auto-generated method stub

	}

}
