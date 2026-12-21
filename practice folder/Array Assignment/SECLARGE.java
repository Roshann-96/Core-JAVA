/*
Q6. Write a java program to give an array, find the second largest element.

*/
public class SECLARGE
{
	public static void main(String x[] )
	{
		int a[] = { 10,50,30,80,60 };
		int large = 0;     //80;
		int sec = 0;      //60;
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] > large )
			{
				int temp = a[i];
				sec = large;
				large = temp;
			}
			else if( a[i] > sec )
			{
				sec = a[i];
			}
			
		}
		System.out.printf("Second Largest is: %d ",sec );
		
	}
}