public class ColumnSum
{
	public static void main(String x[] )
	{
		int a[][] = { {10,20,30},
					  {40,50,60},
					  {70,80,90} };

		for(int i=0; i<a.length; i++)
		{	
			int sum = 0;
			for(int j=0; j<a.length; j++)
			{
				sum = sum + a[j][i];  
			}
			
			System.out.printf(" Column %d Sum = %d \n",i+1 ,sum );
		}
	}
}