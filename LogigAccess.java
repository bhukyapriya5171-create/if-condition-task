
public class LogigAccess {
	public void getAccess(String str) {
		if(str=="admin") {
		 System.out.println("Access grandted");
		}
		System.out.println("invalid");
		
	}

	public static void main(String[] args) {
		 LogigAccess obj=new  LogigAccess();
		 obj.getAccess("admin");

	}

}
