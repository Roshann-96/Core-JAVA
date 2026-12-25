public class BoundrySum
{
	public static void main(String x[] )
	{
		int a[][] = { {1,  2,  3,  4, 5  },
					  {6,  7,  8,  9, 10 },
					  {11, 12, 13, 14, 15},
					  {16, 17, 18, 19, 20} };
		
		int sum = 0;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				if( i == 0 || i == a.length-1 || 
					j == 0 || j == a[i].length-1 )        // not solved
				{
					sum = sum + a[i][j];
				}
			
			}
		}
		System.out.printf(" Boundry Sum is : %d ",sum );
	}
}