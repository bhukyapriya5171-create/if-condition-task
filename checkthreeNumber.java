
public class checkthreeNumber {
	public String getNumber(int num1, int num2, int num3) {
		if(num1>num2 &&num1>num3) {
			return num1 + "is largest";
		}
		if(num2>num1&&num2>num3) {
			return num2+  "is largest";
			}
		if(num3>num1 && num3>num2) {
			return num3 + "is largest";
		}
		return "smallest";
	}

	public static void main(String[] args) { 
		checkthreeNumber obj =new checkthreeNumber();
		String result =obj.getNumber(5,4,8);
		System.out.println(result);

	}

}
