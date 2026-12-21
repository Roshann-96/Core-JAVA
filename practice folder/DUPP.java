public class DUPP
{
	public static void main(String x[])
	{
		int a[] = new int[] {10,20,30,20,40,50,10,50};
		
		System.out.println(" Array is");
		for(int i=0; i<a.length; i++)
		{
			System.out.printf(" %d",a[i] );
		}
		System.out.println("\n Duplicate elements:  ");
		for(int i=0; i<a.length; i++)
		{
			for(int j= i+1; j<a.length; j++)
			{
				if( a[i] == a[j])
				{
					System.out.printf(" %d", a[j] );
				}
			}
		}
		
	}
}