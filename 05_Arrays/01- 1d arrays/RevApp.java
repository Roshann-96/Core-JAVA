
import java.util.*;
public class RevApp
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[5];
		
		System.out.print("Enter a array: " );
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt();
		}
		System.out.print("Array nums : ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("%d ",a[i]);
		}
		
		// revers logic
		
		int start = 0;
		int end = (a.length-1);
		
		while(start <= end)
		{
			int temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			
			start++;
			end--;
		}
		System.out.printf("\nAfter swaping: ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("%d ",a[i]);
		}
		
	}
}