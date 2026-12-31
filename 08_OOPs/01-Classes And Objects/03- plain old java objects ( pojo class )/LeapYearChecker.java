class leapYear 
{
	void isAdd( int year )
	{
		if( year % 4 == 0 || year % 400 == 0)
		{
			System.out.println( " is Leap Year "+year );
		}
		else if( year % 400 == 0)
		{
			System.out.println( " is Leap Year "+year );
		}
		else if( year % 100 == 0 )
		{
			System.out.println( " Not Leap Year "+year );
		}
		else{
			System.out.println("Not Leap Year "+year );
			}
	}
}
public class LeapYearChecker
{
	public static void main(String x[] )
	{
		leapYear y = new leapYear();
		
		y.isAdd( 2028 );
	}
}