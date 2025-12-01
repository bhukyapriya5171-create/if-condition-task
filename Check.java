
public class Check {
	public boolean isDivisibleBy5(int num) {
		if(num%5==0 && num%3==0){
		return  true;
	}
		return false;
	
	}
	public static void main(String[] args) {
		Check obj=new Check();
		System.out.println("Is 15 divisible by 5? " + obj.isDivisibleBy5(15));
	}
		

	}


