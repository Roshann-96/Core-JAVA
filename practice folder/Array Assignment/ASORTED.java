/*

4. Check If Array Is Sorted
 Problem:
Determine whether an array is sorted in non-decreasing order.
Example:
Input: [1, 2, 2, 3, 4]  
Output: true


*/
public class ASORTED
{
	public static void main(String x[] )
	{	
		int a[] ={ 1,2,2,3,4 };
		boolean flag = true;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if( a[i] > a[j] )
				{
					flag = false;
				}
			}
		}
		if( flag )
		{
			System.out.println( true );
		}
		else{
			System.out.println( false );
		}
	}
}