public class COUNT
{
	public static void main(String x[])
	{
		int a[] = {10,20,10,30,20,10,40};
		
		for(int i=0; i<a.length; i++)
		{
			int count = 1;
			for(int k=0; k<i; k++)
			{
				if(a[i] == a[k])
				{
					count = 0;
					break;
				}
			}
			if(count == 0)
				{
					continue;
				}
			
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] == a[j] )
				{	
					count++;
					//System.out.printf("%d \n",a[j] );
				}
			}
			System.out.printf("%d %d \n",a[i],count );
		}
	}
}