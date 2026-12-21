public class MULP
{
	public static void main(String x[])
	{
		show(5,1);
		
	}
	public static void show(int x,int i )
	{
		if( i>5 )
		{
			return;
		}
		System.out.println( x*i );
		show(x,++i);
	}
}