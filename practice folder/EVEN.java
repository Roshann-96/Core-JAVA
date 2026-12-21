import java.util.*;
public class EVEN
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[6];
		
		System.out.printf("Enter 6 array nums ");
		for(int i=0; i<a.length; i++)
		{
				a[i] = xyz.nextInt();
		}
		System.out.println("Array in: ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("%d ",a[i]);
		}
		int b[] = new int[5];
		int j = 0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i] % 2 == 0)
			{	
				b[j] = a[i];
				j++;
			}
		}
		System.out.print("\nEven num is: ");
		for(int i=0; i<j; i++)
		{
			System.out.printf(" %d ",b[i] );
		}	
	}
}