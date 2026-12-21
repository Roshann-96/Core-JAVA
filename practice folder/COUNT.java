import java.util.*;
public class COUNT

{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		int a,count;
		
		System.out.printf("Enter a nums: ");
		a = xyz.nextInt();
		
			count = 0;
			
		while( a > 0)
		{
			count++;
			a = a / 10;
			
		}
		System.out.printf("Count is: %d",count);
	}
}
