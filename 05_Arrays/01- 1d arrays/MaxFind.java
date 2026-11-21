 import java.util.*;
 public class MaxFind
 {
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[5];
		
		System.out.print("Enter value in array: ");
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt();  // 1 5 4 3 2;
		}
		
		int max = 0;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i] > max)
			{
				max = a[i];
			}
		}
		System.out.printf("Max is: %d ",max);
	}
 }