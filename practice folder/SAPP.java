public class MAPP
{
	public static void main(String x[])
	{
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=4; j++)
			{
				if( j==1 || i==4)
				{
					System.out.printf("* ");
				}
			}
			System.out.println( );
		}
	}
	
}