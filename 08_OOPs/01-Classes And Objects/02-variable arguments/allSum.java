class Sum
{
	void calSum(int ...a )
	{
		int s = 0;
		
		for(int i=0; i<a.length; i++ )
		{
			s = s + a[i];
		}
		System.out.printf(" Multiple sum is = %d ", s );
	}
}
public class  allSum
{
	public static void main(String x[])
	{
		Sum s = new Sum();
		s.calSum( 10,20,30,40,50,60 );
	}
}	