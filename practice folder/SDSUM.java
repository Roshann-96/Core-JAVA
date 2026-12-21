import java.util.*;
public class SDSUM
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int a[][] = new int[3][3];
		
		System.out.printf("Enter Array: ");
		for(int i=0; i<a.length; i++ )
		{
			for(int j=0; j<a[i].length; j++)
			{
				a[i][j] = xyz.nextInt();
			}
		}
		System.out.println("Entered Array: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				System.out.printf("%d ",a[i][j]);
			}
			System.out.print("\n");
		}
		int sum = 0;
		for(int i=0; i<a.length; i++)
		{
			int j = a[i].length -1 -i ;
			sum = sum + a[i][j];
			
		}
		System.out.printf("Secondary Diagonal Sum is: %d ",sum);
	}
}