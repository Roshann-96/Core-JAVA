




/*
5. Find Missing Number in 1 to N
Problem:
Find a missing number from 1 to N in array of N-1 size.
Example:
Input: [1, 2, 4, 5], N = 5  
Output: 3
*/
public class MISSINGNUM
{
	public static void main(String x[] )
	{
		int a[] = { 1 , 2 , 4 , 5 };
		int sum = 0;
		for(int i=0; i<a.length; i++)
		{	
			sum = sum + a[i];
		}
		int n = 5; //array add total ;
		int total = n*(n+1) / 2;
		int missing = total - sum ;

		System.out.printf("Missing Num: %d ",missing );
	}
}