public class FINDDUP
{
	public static void main( String x[] )
	{
		int a[] = { 10,20,30,10,40,20,50 };
		
		System.out.printf("Duplicate Element is ");
		for(int i=0; i<a.length; i++)
		{	
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] == a[j])
				{
				System.out.printf("\n %d ",a[i]);
				}
			}
		}
	}
}
