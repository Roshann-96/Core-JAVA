/*
Q8. Write a java program to display only non-zero values from an array.

*/
public class NONZERO
{
	public static void main(String x[] )
	{
		int a[] = { 10, 0, 20, 0, 30, 40, 0 };
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] != 0 )
			{
				System.out.println( a[i] );
			}
		}
	}
}