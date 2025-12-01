
public class DiscountEligliblity {
	public void  getDiscount(double bill) {
		if(bill>500) {
		double discount=bill*0.10;
		System.out.println("Discount=" +discount);
	}
	
	System.out.println("No Discount");


	}	
public static void main(String[] args) {
	 DiscountEligliblity obj =new  DiscountEligliblity();
		obj.getDiscount(550);

	}
}

