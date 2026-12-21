
import java.util.*;
public class CharApp
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		
		char ch;
		
		System.out.printf("Enter a character: ");
		ch = xyz.next().charAt(0);
		
		String str = ( ch >= 65 && ch <= 90  )? " is uppercase" : "Lowercase";
		
		System.out.printf(" %c %s ",ch,str);
	}
}