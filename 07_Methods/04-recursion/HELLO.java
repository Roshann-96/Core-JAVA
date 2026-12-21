public class HELLO
{
	public static void main(String x[])
	{
		show(5);
	}
	public static void show(int x )
	{
		if( x==0 )
		{
			System.out.println(" END");
		}
		else{
			System.out.println("Hi Java Programmer");
			show(--x);
		}	
	}
}