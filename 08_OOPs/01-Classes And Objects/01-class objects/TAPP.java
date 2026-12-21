class T
{
	int a[];
	void setArray( int arr[] )
	{
		a = arr;
	}
	int[] getA()
	{
		a[1] = 100;
		return a;
	}

}
public class TAPP
{
	public static void main(String x[] )
	{
		int m[] = new int[] { 10,20,30,40,50 };
		
		T t = new T();
		
		t.setArray(m);
		int [] result = t.getA();
		
		for(int i=0; i<result.length; i++)
		{
			System.out.printf( " %d", result[i] );
		}	
	}
}
