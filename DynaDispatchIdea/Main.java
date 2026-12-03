class Employee{

	void work() {
		System.out.println("Employee working");
	}
}

class Developer extends Employee{
	
	@Override
	void work(){
		System.out.println("Developer  working");
	}

}

class Manager extends Employee{
	
	@Override
	void work(){
		System.out.println("Manager working");
	}

}




public class Main{
	public static void main(String[] args){

		Employee e1  = new Developer();
		Employee e2  = new Manager();
		e1.work();
		e2.work();
	}
}