import java.util.*;
public class SimpleInterest
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		int p,r,t;
		
		System.out.println("Enter principal: ");
		p = xyz.nextInt();
		
		System.out.println("Enter rate: ");
		r = xyz.nextInt();
		
		System.out.println("Enter time: ");
		t = xyz.nextInt();
		
		
		float simple = ( p*r*t )/100;
		float total = p + simple;
		
		System.out.printf(" Simple Interest: %.1f \n ",simple );
		System.out.printf("Total Amount: %.1f ",total  );
		
		
	}
}