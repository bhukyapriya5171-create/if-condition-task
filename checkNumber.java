
public class checkNumber {
	public String  check( int num) {
		if (num>0) {
			return "positive" ;
		}
		if(num<0) {
			return "negative";
		}
		
	
			return "zero";
		
		}
		public static void main(String[] args) {
			checkNumber obj=new checkNumber();
			System.out.println("check -5"+obj.check(-5));
			
			
		}
		
	    
	
	}


