import java.util.*;
class Add
{
	Scanner xyz = new Scanner(System.in );
	
	int a,b;
	void acceptinput()
	{
		System.out.println("Enter 2 values : "); // User Inpute In Addition Programm
		a = xyz.nextInt();
		b = xyz.nextInt();
	}
	void caladd()
	{
		System.out.printf("Addition is : %d ", a+b );
	}

}
public class ADDITION
{
	public static void main(String x[] )
	{
		Add ad = new Add();
		
		ad.acceptinput();
		ad.caladd();
	}
}
