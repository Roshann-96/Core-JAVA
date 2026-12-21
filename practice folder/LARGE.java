import java.util.*;
public class LARGE
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[][] = new int[3][3];
		
		System.out.println("Enter array: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				a[i][j] = xyz.nextInt();
			}
		}
		System.out.println("Entered Arrays : ");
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
			int large = a[i][0];
			
			for(int j=1; j<a[i].length; j++)
			{
				if(large < a[i][j])
				{
					large = a[i][j];
				}
			}
			System.out.printf("Row %d Largest = %d\n", i+1,large );
		}
	}
}