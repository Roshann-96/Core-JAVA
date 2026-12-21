
/*
	Q. WAP to creat class name as FindMax with two functions
		void findMax(int arr[] ):- this function is used for set array as parameter .
		int Max():- this function can return max vlaue from array
*/
class Max
{
	int m[];
	void findMax(int arr[] )
	{
		m = arr;
	}
	int Max( )
	{
		int max = m[0];
		for(int i=0; i<m.length; i++)
		{
			if( m[i] > max )
			{
				max = m[i];
			}
		}
		return max;
	}
	
}
public class FINDMAX
{
	public static void main(String x[] )
	{
		int a[] = new int[] { 15,25,35,45,55,65 };
		
		Max p1 = new Max();
		
		p1.findMax(a);
		int result = p1.Max();
		
		System.out.printf("Max is %d ",result );
	}
}