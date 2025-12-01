
public class Temperature {
	public 	String CheckTemperature(int temperature) {
		if (temperature>30) {
			return "hot";
			
		}
		return "cool";
		
	}

	public static void main(String[] args) {
		 Temperature obj = new  Temperature();
		 String result = obj. CheckTemperature(35);
		 System.out.println(result);
		

	}

}
