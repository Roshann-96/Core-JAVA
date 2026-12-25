public class TRANSPOSE
{
	public static void main(String x[] )
	{
		int a[][] = { {1,2,3},
					  {4,5,6} };
		
		for(int i=0; i<a[0].length; i++)
		{
			for(int j=0; j<a.length; j++)
			{
				System.out.printf(" %d",a[j][i] );
			}
			
			System.out.print("\n");
		}
		
	}
}