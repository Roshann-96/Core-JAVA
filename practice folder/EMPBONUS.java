import java.util.*;
public class EMPBONUS
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int salary,experience;
		
		System.out.print("Enter your salary: ");
		salary = xyz.nextInt();
		
		System.out.print("Enter your experience: ");
		experience = xyz.nextInt();
		
		if( experience >= 5 && salary < 50000)
		{
			System.out.println("15% Bonus ");
		}
		else if( experience >= 3 && salary < 30000)
		{
			System.out.printf("10% Bonus ");
		}
		else{
			System.out.println("5% Bonus ");
		}
 	}
}