
//fuction 
class Employee {
	
	String name;
	String department;
	String email;
	Double sal;
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return name;
	}
	
	public int calSal(int sal){
		return sal+100;
	}
	
}

class Manager extends Employee{
	
	public int calSal(int sal){
		return sal+1000;
	}
}

public class Test{
	public static void main(String x[]){
		
		Employee e1 = new Manager();
	
		
		System.out.println(e1.calSal(200));
	}
}
