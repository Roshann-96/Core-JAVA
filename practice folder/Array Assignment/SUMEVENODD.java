/*
Q9. Write a java program to calculate the sum of even or odd numbers in a given array
*/
public class SUMEVENODD
{
	public static void main(String x[] )
	{
		int a[] = {10, 15, 20, 25, 30};
		int even = 0;
		int odd = 0;
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] % 2 == 0 )
			{
				even = even + a[i];
			}
			else{
				odd = odd + a[i];
			}
		}
		System.out.printf("\nEven sum: %d ",even );
		System.out.printf("\nOdd sum: %d ", odd );
	}
}