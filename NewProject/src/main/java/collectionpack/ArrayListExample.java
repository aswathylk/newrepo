package collectionpack;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
ArrayList<String> a=new ArrayList<String>();
a.add("red");
a.add("green");
a.add("blue");
System.out.println(a);
ArrayList<String> b=new ArrayList<String>();
b.add("apple");
b.add("banana");
b.add("guava");
System.out.println(b);
//add All to adding one list to another list or collection
System.out.println(a.addAll(b));
System.out.println(a);
System.out.println(b);
//contains All to check weather a collection is present in another
System.out.println(a.containsAll(b));
System.out.println(b.containsAll(a));
//iterator
Iterator<String> it=a.iterator();
while(it.hasNext())
{
	System.out.println(it.next());
}
it.remove();
System.out.println(a);


		

	}

}
