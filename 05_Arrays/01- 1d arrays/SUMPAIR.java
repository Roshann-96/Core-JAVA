public class SUMPAIR{
	public static void main(String x[] )
	{
		int a[] = { 5,6,1,2,3,4 };
		int k = 7;
	
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] + a[j] == k )
				{
					System.out.printf(" (%d ,%d) " , a[i],a[j] );
				}
			}
		}
	}
}	