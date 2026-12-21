import java.util.*;
public class SUMDIGIT
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int n ,sum;
		System.out.printf("Enter digits: ");
		n = xyz.nextInt();
		
		sum = 0;
		
		while( n > 0)
		{
			sum = sum + n % 10;
			n = n / 10;
		}
		System.out.printf("Sum of digits is: %d ", sum);
	}
	
}