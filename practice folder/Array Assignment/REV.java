/*

Q2. Write a java program to display the reverse array.

*/
public class REV
{
	public static void main(String x[])
	{
		int a[] = { 10,20,30,40,50 };
		
		System.out.printf("Array Reverse is : ");
		for(int i=a.length -1; i>=0; i--)
		{
			System.out.printf("%d ",a[i] );
		}
	}
}