class Box<T>{
	T value;

	void setvalue(T value){
		this.value = value;

	}

	T getvalue(){
		return value;
	}
}



public class Main{
	public static void main(String[] args){
	 Box<String> box1 = new Box<>();
	 Box<Integer> box2 = new Box<>();

	 box1.setvalue("Shivam");
	 box2.setvalue(100);


	 System.out.println(box1.getvalue());
	 System.out.println(box2.getvalue());
	}
}