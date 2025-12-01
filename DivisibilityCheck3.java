
public class DivisibilityCheck3 {
	public void checknumber(int num) {
		if (num%3==0&& num%5==0) {
			System.out.println("Divisible by 3 and 5");
		}
		if(num%5==0) {
			System.out.println("Divisible  by 5");
		}
		if (num%3==0) {
			System.out.println("Divisble by 3");
		}
	}

	
	

	public static void main(String[] args) {
		 DivisibilityCheck3 obj= new  DivisibilityCheck3();
		 obj.checknumber(10);
		

	}

}
