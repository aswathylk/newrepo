package collectionpack;

import java.util.ArrayList;
import java.util.List;

public class ListCollection {

	public static void main(String[] args)
	{
		List<String> li=new ArrayList<String>();
		System.out.println(li);
		//add elements in the collection
		li.add("red");
		li.add("red");
		li.add("blue");
		System.out.println(li);
		//set to set new elemnts in collection it replace the corrent elent to new elemnt TODO Auto-generated method stub
li.set(2,"black");
System.out.println(li);
//index of() to return index of the element
li.indexOf("black");
System.out.println(li.indexOf("black"));
System.out.println(li.indexOf("red"));
System.out.println(li.indexOf("white"));
//last indexof
System.out.println(li.lastIndexOf("red"));//last occurence
//contains to check elemnt present of not
System.out.println(li.contains("red"));
System.out.println(li.contains("dark"));

//is Empty to check whethr 
System.out.println(li.isEmpty());
//remove to remove the particular index element
System.out.println(li.remove(2));
System.out.println(li.remove(0));
System.out.println(li);
//get to get the elements frm particular index
System.out.println(li.get(0));
//System.out.println(li.get(1));
//size
System.out.println(li.size());
li.add("black");
li.add("white");
System.out.println(li);
System.out.println(li.size());
//for(int i=0;i<li.size());
for(int i=0;i<=2;i++)
{
	System.out.println(li.get(i));
}
for(String a:li)
	
{
	System.out.println(a);
}



	}

}
//set
