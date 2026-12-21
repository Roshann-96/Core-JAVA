/*
7. Find Intersection of Two Arrays
 Problem:
Print common elements in two arrays using brute force.
Example:
Input: arr1 = [1, 2, 3], arr2 = [2, 3, 4]  
Output: 2, 3

*/
public class COMMONNUM
{
	public static void main (String x[])
	{
		int a[] = { 1,2,3 };
		int b[] = { 2,3,4 };
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<b.length; j++)
			{
				if( a[i] == b[j] )
				{
					System.out.printf("%d ,",a[i] );
				}
			}
		}
	}
}