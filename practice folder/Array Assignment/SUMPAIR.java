
/*
2. Problem:
Count all pairs in an array whose sum is equal to a given number.
Input: arr = [1, 5, 7, -1, 5], sum = 6
Output: 3 (pairs: (1,5), (7,-1), (1,5))
*/

public class SUMPAIR
{
	public static void main(String x[] )
	{
		int a[] = { 1, 5 ,7 , -1 , 5 };
		int sum = 6;
		
		System.out.print(" pairs: ");
		for( int i=0; i<a.length; i++ )
		{
			for(int j=i+1; j<a.length; j++ )
			{
				if( a[i] + a[j] == sum  )
				{
					System.out.printf( "(%d,%d) , ", a[i],a[j] );
				}
			}
		}
	}
} 