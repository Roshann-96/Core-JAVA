import java.util.*;
public class SEARCHKEY
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		int no , rem , key;
		
		System.out.println("Enter a number: ");
		no = xyz.nextInt();
		
		System.out.println("Enter search key: ");
		key = xyz.nextInt();
		
		boolean Flag = false;
		while( no != 0)
		{
			rem = no % 10;
			no = no / 10;
			
			if( rem == key)
			{
				Flag = true;
				break;
			}
		}
		if( Flag )
		{
			System.out.println("Digit is Found ");
		}
		else{
			System.out.println("Digit Not Found");
		}
	}
}
 