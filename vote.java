
public class vote {
	public boolean canVote(int age) {
		if(age>18) {
		return true;
		
	}
	
			return false;
		}

	public static void main(String[] args) {
	 vote obj = new vote();
	 boolean result=obj.canVote(20);
	 System.out.println(result);

	}

}
