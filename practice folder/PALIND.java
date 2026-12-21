import java.util.*;
public class PALIND
{
	public static void main(String x[])
	{
		 Scanner xyz = new Scanner(System.in);
		 
		int n , rev = 0;
		
		System.out.printf("Enter a num: ");
		n = xyz.nextInt();
		
		int orig = n;
		while( n > 0)
		{
			
			rev = rev * 10 + n % 10;
			n = n / 10;
		}
		if( orig == rev)
		{
			System.out.printf("Palindrome No");
		}
		else
		{
			System.out.printf("Not palindrome");
		}
	}
}