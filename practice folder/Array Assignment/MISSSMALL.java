/*
Q4. Write a program in java to find the smallest missing element from a sorted array?
		Expected Output :
		The given array is : 0 1 3 4 5 6 7 9
		The missing smallest element is: 2

*/
public class MISSSMALL
{
	public static void main(String x[])
	{
		int a[] = { 0,1,3,4,5,6,7,9 };
		
		for(int i=0; i<a.length-1; i++)
		{
			if( a[i+1] - a[i] > 1 )
			{
				System.out.println( a[i] + 1 );
				break;
			}
		}
	}
}