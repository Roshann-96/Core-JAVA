import java.util.*;
public class SumApp
{
	public static void main(String x[])
	{
		Scanner xyz =new Scanner(System.in);
		
		int n;
		
		System.out.print("Enter number of sum: ");
		n = xyz.nextInt();
		
		int sum = 0;
		
		for(int i=1; i<=n; i++)
		{
			sum = sum + i;
		}
		System.out.printf("Sum is : %d",sum); 
	}
}