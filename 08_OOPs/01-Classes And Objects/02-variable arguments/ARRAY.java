class App
{
	void passValue(int ...a ) 
	{
		for(int i=0; i<a.length; i++ )
		{
			System.out.printf("%d ",a[i] );
		}
	}

}
public class ARRAY
{
	public static void main(String x[])
	{
		App s = new App();
		s.passValue( 10,20,30,40,50,70 );  //Pass by Array Using Variable Argument
		
	}
}