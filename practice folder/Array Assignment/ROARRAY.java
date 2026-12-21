/*

Q3. Write a program in java to rotate an array by N positions ?

	Expected Output:

	The given array is: 0  3  6  9  12  14  18  20  22  25  27

	From 4th position the values of the array are: 12 14 18 20 22 25 27 
	Before 4th position the values of the array are: 0  3  6  9 
	After rotating from 4th position the array is:

	12 14 18 20 22 25 27 0 3  6 9

*/
public class ROARRAY
{
	public static void main(String x[] )
	{	
		int a[] = { 0,3,6,9,12,14,18,20,22,25,27 };
		int b[] = new int[ a.length ];
		int j = 0;
		
		for(int i=4; i<a.length; i++)
		{
			b[j] = a[i];
			j++;
		}
		for(int i=0; i<4; i++)
		{
			b[j] = a[i];
			j++;
		}
		for( j=0; j<b.length; j++)
		{
			System.out.printf(" %d ",b[j] );
		}
	}
}