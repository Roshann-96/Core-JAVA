/*
Q7. Write a java program to count the frequency of each element in a given array.

*/
public class FRECOUNT
{
	public static void main(String x[])
	{
		int a[] = { 10,20,10,30,20,10 };
		
		for(int i=0; i<a.length; i++)
		{
			int count = 0;
			for(int j=0; j<a.length; j++)
			{
				if( a[i] == a[j] )
				{
					count++;
				}
			}
			System.out.printf("%d occurs %d times \n",a[i] , count );
		}
	}
}