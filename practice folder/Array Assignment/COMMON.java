/*
Q10. Write a java program to find common elements between two arrays.

*/
public class COMMON
{
	public static void main(String x[] )
	{
		int a[] = { 10, 20, 30, 40 };
		int b[] = { 20, 40, 50, 60 };
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<b.length; j++)
			{
				if( a[i] == b[j] )
				{
					System.out.println( a[i] );
				}
			}
		}
	}
}
