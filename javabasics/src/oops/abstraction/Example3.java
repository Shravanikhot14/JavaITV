package oops.abstraction;

public class Example3 {
	
	public static void main(String[] args) {
		
//		Classic classic=new Classic();
//		classic.menu();
//		classic.order();
//		classic.bill();
		
		
		Restaurant restaurant=new Arasa();
		restaurant.menu();
		restaurant.order();
		restaurant.bill();
		
		System.out.println("-----------------------------------");
		
		//multiple inheritance
		
		C c=new C();
		c.add(10, 2);
		c.sub(12, 6);
	}

}
