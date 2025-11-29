package day2;

public class Maths {
	int a, b;
	public static void main(String[] args) {
		
		//create an object of Maths class
		Maths m = new Maths();
		//accessing the methods of the class Maths
		int result = m.Addition(m.a, m.b);
		System.out.println(result);
		
		//accessing a static method
//		Subtraction();
		
		
	}

	//constructor - same name as the class Name - gets triggered automatically
	// when a class object is created
	public Maths() {
		a = 10;
		b = 90;
	}
	
	
	
	//public --> accessible across the entire project
	//default --> accessible across all Classes in the same package
	//private --> accessible only in the same class
	//protected --> accessible in the same class and child class (inheritance)
	
	private int Addition(int a, int b) {
		System.out.println("Addition");
		return (a+b);
	}
	
	public static void Subtraction() {
		System.out.println("Subtraction");
	}

}
