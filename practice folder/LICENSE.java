import java.util.*;
public class LICENSE
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int age;
		boolean license;
		
		System.out.print("Enter your age: ");
		age = xyz.nextInt();
		
		System.out.print("Do you have a license(true/false): ");
		license = xyz.nextBoolean();
		
		
		if( age >= 18 && license )
		{
			System.out.println("Can Drive");
		}
		if( age >= 18 && !license )
		{
			System.out.println("Get License");
		}
		if( age < 18)
		{
			System.out.println("Not Eligible");
		}
		
	}
}