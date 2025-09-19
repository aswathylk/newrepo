package collectionpack;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayCollections {

	public static void main(String[] args)
	{
		ArrayList<String> a=new ArrayList<String>();
		a.add("red");
		a.add("green");
		a.add("blue");
		System.out.println(a);
System.out.println(a.get(0));
//Iterator<String> it=a.iterator();
//while(it.hasNext())
//{
//	System.out.println(it.next());
//}
System.out.println(a.remove(2));
System.out.println(a);
System.out.println(a.contains("red"));
System.out.println(a.contains("dark"));
	}

}
