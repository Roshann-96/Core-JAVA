/*
Q4. Write a java program to copy one array to another array.

*/
public class COPYARRAY
{
	public static void main(String x[] )
	{
		int a[] = { 10,20,30,40,50,60 };
		int b[] = new int[a.length];
		
		for(int i=0; i<a.length; i++)
		{
			b[i] = a[i];
			//b++;
		}
		for(int i=0; i<a.length; i++)
		{
			System.out.printf(" %d " , b[i] );
		}
	}
}