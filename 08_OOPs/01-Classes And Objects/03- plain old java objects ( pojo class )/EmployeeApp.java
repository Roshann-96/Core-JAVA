class Emp
{
	private int id;
	private String name;
	private int sal;
	
	public void setId(int i )
	{
		id = i;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String n )
	{
		name = n;
	}
	public String getName()
	{
		return name;
	}
	public void setSal(int s )
	{
		sal = s;
	}
	public int getSal()
	{
		return sal;
	}
}
public class EmployeeApp
{	
	public static void main(String x[] )
	{
		Emp e1 = new Emp();
		
		e1.setId( 12 );
		e1.setName(" Roshan dhangar ");
		e1.setSal( 50000 );
		
		System.out.printf("   Employee Id : %d\n  " ,e1.getId() );
		System.out.printf(" Employee Name : %s\n ", e1.getName() );
		System.out.printf("  Employee Salary : %d\n ", e1.getSal() );
	}
}