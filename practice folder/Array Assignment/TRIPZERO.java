/*
2. Check for Triplets with Zero Sum
Problem:
Check if any three elements in the array sum to 0.
Example:
Input: [-1, 0, 1, 2, -1, -4] 
Output: (-1, 0, 1), (-1, -1, 2)

*/
public class TRIPZERO
{
	public static void main(String x[] )
	{
		int a[] = { -1, 0, 1, 2, -1, -4 };
		int b = 0;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				for(int k=j+1; k<a.length; k++)
				{
					if( a[i] + a[j] + a[k] == b )
					{
						System.out.printf(" (%d,%d,%d ) " ,a[i], a[j],a[k] );
					}
				}	
			}
		}
	}
}