package oops.abstraction;

public class Arasa implements Restaurant{

	@Override
	public void menu() {
		System.out.println("Arasa menu");
	}

	@Override
	public void order() {
		System.out.println("Arasa orders");
		
	}

	@Override
	public void bill() {
		System.out.println("Arasa bills");
		
	}

}
