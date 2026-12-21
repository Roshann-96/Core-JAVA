import java.util.*;
public class TableNum
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int n;
		
		System.out.print("Enter table num: ");
		n = xyz.nextInt();
		
		int mul = 0;
		System.out.print("table:  ");
		
		for(int i=1; i<=10; i++)
		{
			mul = n * i;
			System.out.printf(" %d", mul);
		}
	}
}