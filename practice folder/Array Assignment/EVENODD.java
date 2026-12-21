/*
6. Count Number of Even and Odd Elements
 Problem:
Count how many even and odd elements are present.
Example:
Input: [1, 2, 3, 4, 5, 6]  
Output: Even: 3, Odd: 3


*/
public class EVENODD
{
	public static void main(String x[] )
	{
		int a[] = { 1,2,3,4,5,6 };
		int even = 0;
		int odd = 0;
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] % 2 == 0 )
			{
				even++;
			}
			else{
				odd++;
			}
		}
		System.out.printf(" Even: %d , Odd: %d ", even ,odd );
	}
}