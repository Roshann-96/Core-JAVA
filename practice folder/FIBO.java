import java.util.*;
public class FIBO
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int n = 7;
		System.out.printf("Enter nums: ");
		n = xyz.nextInt();
		
		int a = 0;
		int b = 1;
		
		int sum;
		for(int i=1; i<=n; i++)
		{
			System.out.println( a);
			
			sum = a + b;
			a = b;
			b = sum;
		}
	}
	
}