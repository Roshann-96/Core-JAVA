import java.util.*;
public class EligibleExam
{
	public static void main( String x[])
	{
		Scanner xyz = new Scanner( System.in);
		
		int a;
		System.out.println("Enter your attendance: ");
		a = xyz.nextInt();
		
		if( a >= 75 )
		{
			System.out.println("Eligible for exam");
		}
		else
		{
			System.out.println("Not Eligible exam");
		}	
		
	}
}