class Student
{
	private String name;
	private int id;
	private String dep;
	private String collage;
	private long mob;
	
	public void setName( String name )
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
	public void setId( int id )
	{
		this.id = id;
	}
	public int getId()
	{
		return id;
	}
	public void setDep( String dep )
	{
		this.dep = dep;
	}
	public String getDep()
	{
		return dep;
	}
	public void setCollage( String collage )
	{
		this.collage = collage;
	}
	public String getCollage( )
	{
		return collage;
	}
	public void setMob( long mob )
	{
		this.mob = mob;
	}
	public long getMob( )
	{
		return mob;
	}
}
class Manage
{	
	private Student manage;
	void addStudent( Student manage )
	{
		this.manage = manage;
	}
	void passStudent()
	{
		String Name = manage.getName();
		int Id = manage.getId();
		String Dep = manage.getDep();
		String Collage = manage.getCollage();
		long Mob = manage.getMob();
		
		System.out.println( "\nStudent Name = "+Name+ "\nStudent Id = " +Id+ "\nStudent Department = " +Dep+ "\nStudent Collage Name = " +Collage+ "\nStudent Mob = " +Mob );
	}	
}
public class studentManagement
{
	public static void main(String x[] )
	{
		Student s = new Student();
		Manage  m = new Manage();
	
		s.setName(" Roshann  ");
		s.setId( 12 );
		s.setDep(" E&Tc Student ");
		s.setCollage(" GF ");
		s.setMob( 9623014625L );
	
		m.addStudent( s );
		m.passStudent();
	}	
}