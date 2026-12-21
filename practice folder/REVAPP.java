public class REVAPP
{
	public static void main(String x[])
	{
		int a,rev;
		
			a = 12345;
			rev = 0;
			
		while( a > 0)
		{
			rev = rev *10 + a%10;
			a = a/10;
		}
		System.out.println(  rev);
	}
}