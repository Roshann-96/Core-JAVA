/*
Q5. Write a java program to remove duplicated values from arrays.

*/
public class REMDUP
{
	public static void main(String x[] )
	{
		int a[] = { 10,20,10,30,20,40 };
		
		for(int i=0; i<a.length; i++)
		{	
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] == a[j]  )
				{
					System.out.printf("%d ",a[j] );
				}
			}
		}
	}
}