class Employee {

	void work(){
		System.out.println("Employee working");
	}

}

class Developer extends Employee{

	void writesCode(){
		System.out.println("Developer writes Codes !!");
	}

}






public class Main{
	public static void main(String[] args){
		//Employee e1 = new Employee();
		Employee e2 = new Developer();
		// e1.work();
		e2.work();
	}
}