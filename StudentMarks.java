
public class StudentMarks {
	public  String getResult(int marks) {
		if(marks>=35) {
			return "pass";
		}
		return "fail";
	}
	

	public static void main(String[] args) {
		StudentMarks obj =new StudentMarks();
		String result = obj.getResult(45);
		System.out.println(result);
		

	}

}
