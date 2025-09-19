package collectionpack;

import java.util.HashSet;
import java.util.Set;

public class Setoperation 
{

	public static void main(String[] args) 
	{
		Set<String> s=new HashSet<String>();
		s.add("red");
		s.add("red");//duplication does not allow
		s.add("green");
		s.add("blue");
		s.add("yellow");
		System.out.println(s);
		Set<String> n=new HashSet<String>();
		n.add("potato");
		n.add("tomato");
		n.add("onion");
		n.add("okra");
		System.out.println(n);
	//add all,contains,contains all,is empty,clear,remove(object base)
		System.out.println(s.addAll(n));
		System.out.println(s);
		System.out.println(s.contains("red"));

		System.out.println(s.containsAll(n));
		System.out.println(s.remove("red"));
		System.out.println(s);
		s.clear();
		System.out.println(s);
		System.out.println(s.isEmpty());

	}

}
