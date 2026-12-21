/*
Q1. Write a java program to search an element in an array , its element found or not.

*/
public class SearchEle
{
	public static void main(String x[] )
	{
		int a[] = { 10,20,30,40,50 };
		int search = 30;
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] == search )
			{
				System.out.printf(" Search Element found: %d ",a[i] );
			}
		}
	}
}