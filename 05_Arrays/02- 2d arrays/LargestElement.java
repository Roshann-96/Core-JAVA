class LargestElement
{
	public static void main(String x[] )
	{	
		int a[][] = { {12,45,23},
					  {67,34,89},
					  {21,56,10} };
		int large = 0;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<a.length; j++)
			{
				if( large < a[i][j] )
				{
					large = a[i][j];
				}
			}
		}
		System.out.println("Largest element is: "+ large );
	}
}