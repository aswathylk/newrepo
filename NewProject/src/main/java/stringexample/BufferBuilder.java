package stringexample;

import java.awt.Graphics2D;

public class BufferBuilder {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
StringBuffer s=new StringBuffer("hello");
StringBuilder s1=new StringBuilder("hi");
System.out.println(s);
System.out.println(s1);
//append
System.out.println(s.append("world"));
System.out.println(s.append(s1));
System.out.println(s.insert(5,"achu"));
System.out.println(s.replace(5,9, "java"));
//delete
System.out.println(s.delete(5, 9));
//reverse
System.out.println(s.reverse());
System.out.println(s.charAt(0));
	}

}
