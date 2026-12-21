/*
3. Count All Pairs with Difference k
 Problem:
Find all pairs (i, j) such that |arr[i] - arr[j]| = k.
Example:
Input: arr = [1, 5, 3, 4, 2], k = 2  
Output: (1,3), (5,3), (3,1), (4,2)

*/
public class COUNT
{
	public static void main(String x[] )
 {
	
	int a[] = { 1,5,3,4,2 };
	int k = 2;
	
	for(int i=0; i<a.length; i++)
	{
		for(int j=i+1; j<a.length; j++)
		{
			if( (a[i] - a[j]) == k || a[j] - a[i] == k )
			{
				System.out.printf(" (%d,%d)",a[i],a[j] );
			}
		}
	}
 }	
}