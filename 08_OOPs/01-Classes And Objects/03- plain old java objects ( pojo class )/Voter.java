class isEligible
{
	void age( int age )
	{
		if( age ==  18 ||  age > 18 )
		{
			System.out.printf( "Eligible For Voting ");
		}
		else{
			System.out.printf("Not Eligible For Voting ");
			}	
	}
}
public class Voter
{
	public static void main(String x[] )
	{
		isEligible e1 = new isEligible();
		
		e1.age( 20 );
	}
}