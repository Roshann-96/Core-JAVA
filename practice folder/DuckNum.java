import java.util.*;
public class DuckNum
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int num,rem;
		System.out.println("Enter a number: ");
		num = xyz.nextInt();
	
		boolean Flag = false;
		
		while( num != 0 )
		{
			rem = num % 10;
			num = num / 10;
			
			if( rem == 0)
			{
				Flag = true;
				break;
			}
		}	
		if( Flag)
		{	
			System.out.println("num is duck");
		}
		else{
			System.out.println("num is not duck");
		}
				
	}
}