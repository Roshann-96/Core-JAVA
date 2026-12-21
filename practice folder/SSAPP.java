public class SSAPP
{
	public static void main(String x[])
	{
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
				if( j==i)
				{
					System.out.printf(" 1 ");
				}
				else{
						System.out.printf(" 0 ");
					}
			}
			System.out.println( );
		}
	}
}