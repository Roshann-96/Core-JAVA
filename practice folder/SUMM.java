import java.util.*;
public class SUMM
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[] = new int[5];
		int sum = 0;
		
		System.out.println("Enter array");
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt();
		}
		
		System.out.println("Array is ");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf("%d ", a[i]);
		}
		for(int i=0; i<a.length; i++)
		{
			sum = sum + a[i];
		}
		System.out.printf("\nArray sum iss: %d ",sum );
	}
}