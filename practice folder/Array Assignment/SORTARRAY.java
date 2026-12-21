/*
Q5. Write a java program to sort a given array in ascending & descending order.

*/
import java.util.*;
public class SORTARRAY
{
	public static void main(String x[])
	{
		int a[] = { 5, 2, 8, 1, 9, 3 };
		
		Arrays.sort(a);
		
		System.out.printf ("\n Ascending order: ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf(" %d ", a[i] );
		}
		
		System.out.printf("\n Descending order: ");
		for(int i=a.length-1; i>=0; i--)
		{
			System.out.printf(" %d ",a[i] );
		}
	}
}