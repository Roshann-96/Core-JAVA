
import java.util.*;
public class FDupl
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[10];
		System.out.print("Enter value in array: ");
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt(); 
		}
		
		System.out.print("Display array after sorting: ");
		Arrays.sort(a);
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("%d ",a[i]);
		}
		
		int count = 1;
		
		for(int i=1; i<a.length; i++)
		{
			if( a[i] == a[i-1] )
			{
				count++;
			}
			else{
				if( count > 1)
				{
					System.out.printf("\n%d -----> %d ", a[i-1], count);
				}
				count = 1;
			}	
		}
		
	}
}