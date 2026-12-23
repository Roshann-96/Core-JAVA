public class SMALLE
{
	public static void main( String x[] )
	{
		int a[][] = {  {25, 12, 45},
                       {8, 34, 19},
                       {56, 3, 21}
					};
			
		int small = a[0][0];
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				if( a[i][j] < small )
				{
					small = a[i][j];
				}
			}
		}
		System.out.println( "Smallest : " + small );
	}
}