public class TARRAY
{
	public static void main(String x[])
	{
		int a[][] = { {1,2,3},{4,5,6} };
		int b[][] = new int[3][2];
		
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
		for(int i=0; i<b.length; i++)
		{
			for(int j=0; j<b[i].length; j++)
			{
				b[i][j] = a[j][i];
				
				System.out.printf("%d ",b[i][j]);
			}
			System.out.printf("\n");
		}
	}
}