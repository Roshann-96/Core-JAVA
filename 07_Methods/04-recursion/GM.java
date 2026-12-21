public class GM
{
	public static void main(String x[])
	{
		show(5);
		
	}
	public static void show(int n )
	{
		if( n==0 )
		{
			System.out.println(" END "+ n );
		}
		else{
			show( n-1 ); //recursion call
				System.out.printf(" Good Morning %d\n",n );
		}
	}
}