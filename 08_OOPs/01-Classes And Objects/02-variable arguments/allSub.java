class Sub
{
	void calSub(int ...x )
	{
		int s = 0;
		for(int i=0; i<x.length; i++)
		{
			s = s + x[i];
		}
		System.out.printf("Sub is = %d ", s - 100 ); //  Total sum is : 210 - 100;
	}
}
public class allSub
{
	public static void main(String x[] )
	{
		Sub s = new Sub();
		s.calSub(10,20,30,40,50,60 );
	}

}