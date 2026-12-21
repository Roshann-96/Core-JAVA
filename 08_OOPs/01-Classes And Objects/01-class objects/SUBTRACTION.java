class Sub
{
	int a,b;
	void setvalue(int x ,int y )
	{
		a = x;
		b = y;
	}
	void showsub()
	{
		System.out.printf("Subtraction is : %d ",a-b );
	}

}
public class SUBTRACTION
{
	public static void main(String x[] )
	{
		Sub a1 = new Sub();
		
		a1.setvalue( 20,10 );
		a1.showsub();
	}
}