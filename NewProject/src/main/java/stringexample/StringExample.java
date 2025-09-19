package stringexample;

public class StringExample {

	public static void main(String[] args) {
		String s="hello";
		System.out.println(s);
		String s1=new String("hi");
		System.out.println(s1);
		//length method
		System.out.println(s.length());
//concatenation
		System.out.println(s.concat(s1));
		System.out.println(s.concat("world"));
		//to uppercase
	System.out.println(s.toUpperCase());
	//to lowercase
	System.out.println(s.toLowerCase());
	String s2="";
	System.out.println(s2.isEmpty());
	//contains
	String s3="hai its me aswathy";
	System.out.println(s3.contains("aswathy"));
	System.out.println(s3.contains(s3));
System.out.println(s.contains(s1));
//equals
String s5="java";
String s6="java";
String s7="Java";
String s8="selenium";
System.out.println(s5.equals(s6));
System.out.println(s7.equals(s6));
System.out.println(s7.equals(s8));
//equalIgnore case
System.out.println(s6.equalsIgnoreCase(s7));
String s9=new String("java");
System.out.println(s9.equals(s5));
System.out.println(s9==s5);
//value Of;
int b=6;
System.out.println(String.valueOf(b));
System.out.println(s.charAt(0));

	}
}
