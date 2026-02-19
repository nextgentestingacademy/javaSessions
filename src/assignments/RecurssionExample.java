package assignments;

public class RecurssionExample {
	int a;
	
	public RecurssionExample(int a) {
		this.a = a;
	}

	public void countdown(int number) {
		
//		for(int i=number;i>=0;i--) {
//			System.out.println(i);
//		}
		
		if(number>=0) {
			System.out.println(number);
			countdown(--number);
		}
		
	}
	
	public static void main(String[] args) {
		RecurssionExample r = new RecurssionExample(10);
		r.countdown(r.a);
	}

}
