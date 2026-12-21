
public class ROARRAY
{
	public static void main(String x[])
	{
		int a[][] = { {1,2,3},{4,5,6} };
		
		System.out.println("Display Array: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				System.out.printf("%d ",a[i][j]);
			}
			System.out.print("\n");
		}
		System.out.println("Display After Array: ");
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a[i].length; j++)
			{
				System.out.printf("%d ",a[j][i]);
			}
		}
	}
}