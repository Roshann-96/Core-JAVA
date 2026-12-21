import java.util.*;
public class RROW
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		int a[][] = new int[3][3];
		
		System.out.println("Enter Array");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				a[i][j] = xyz.nextInt();
			}
		}
		System.out.println("Entered Array is");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				System.out.printf("%d ",a[i][j]);
			}
			System.out.print("\n");
		}
		System.out.println("After Awap");
		for(int i=0; i<a.length; i++)
		{
			for(int j=a[i].length -1; j>=0; j--)
			{
				System.out.printf("%d ", a[i][j]);
			}
			System.out.print("\n");
		}
	}
}