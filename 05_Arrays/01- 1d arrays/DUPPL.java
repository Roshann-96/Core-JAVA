import java.util.*;
public class DUPPL
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[7];
		
		System.out.println("Enter Array nums: ");
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt();
		}
		System.out.println(" Array is: ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf(" %d", a[i] );
		}
		System.out.println("\nDuplicate elements: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] == a[j] )
				{
					System.out.printf(" %d",a[j] );
				}
			}
		}
	}
}