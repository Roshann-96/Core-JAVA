/*

Q1. Write a program in java to delete an element at desired position from an array.

	Test Data :

	Input the size of array : 5

	Input 5 elements in the array in ascending order :
	1   2    3    4    5
	
	Input the position where to delete : 3

	Expected Output: The new list is : 1 2 3 5

*/
public class POSDELETE
{
	public static void main(String x[])
	{
		int a[] = { 1,2,3,4,5 };
		int ind = 3;
		
		for(int i=0; i<a.length; i++)
		{
			if( i == ind )
			{
				a[i] = a[i+1];
			}
		}
		for(int i=0; i<a.length -1; i++)
		{
			System.out.println( a[i] );
		}
	}
}