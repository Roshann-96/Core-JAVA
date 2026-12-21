public class GAPP
{
	public static void main(String x[])
	{
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if( j==1 || i==5 || j==6-i)
				{
					System.out.printf(" *");
				}
				else{
					System.out.printf(" ");
				}
			}
			System.out.printf("\n");
		}
			
	}
}