class Mul
{
	int a,b;
	void passValue( int x,int y )
	{
		a = x;
		b = y;
	}
	int mulValue()
	{
		return a*b;
	}
}
public class Multp
{
	public static void main(String x[] )
	{
		Mul m1 = new Mul();
		
		m1.passValue( 10,20 );
		m1.mulValue();
		
		System.out.println("Mulplication is : " + m1.mulValue() );
	}
}