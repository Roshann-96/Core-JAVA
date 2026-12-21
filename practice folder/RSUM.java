import java.util.*;
public class RSUM
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[][] = new int[3][3];
		
		System.out.println("Enter matrix: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				a[i][j] = xyz.nextInt();
			}
		}
		System.out.println("Display matrix");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				System.out.printf("%d ",a[i][j]);
			}
			System.out.print("\n");
		}
	
		for(int i=0; i<a.length; i++)
		{
			int sum = 0;
			for(int j=0; j<a[i].length; j++)
			{
				sum = sum + a[i][j];
			}
		
			System.out.print("\n" );
			System.out.printf("Row %d sum: %d ",i+1, sum );
		
		}
		
		
	}
}