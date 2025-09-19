package interphase;

public interface Parent 
{
public static final int a=5;//static constant or int a=5 can use
int b=4;//this also constant
public abstract void sum();
default void display()//this may not use
{
	System.out.println("This is the default method");
}
public static void show()//this may not use
{
	System.out.println("this is the ststic method");
}
}
