
import java.util.*;
class Max
{
	int a[];
	void setArray(int arr[] )
	{
		a = arr;
	}
	int getMax()
	{
		int max = 0;
		for(int i=0; i<a.length; i++)
		{	
			if( a[i] > max )
			{
				max = a[i];
			}
		}
		return max;
	}
}
public class MaxFind
{
	public static void main(String x[] )
	{
		Max p1 = new Max();
		
		int a[] = new int[6];
		Scanner xyz = new Scanner(System.in);

		System.out.printf("Enter value in Array: ");
		for(int i=0; i<a.length; i++)
		{
			a[i] = xyz.nextInt();           // User input from array .
		}
		p1.setArray(a);
		int MaxValue = p1.getMax();
		
		System.out.println("MaxValue from array is: " + MaxValue );
	}
}