package oops.abstraction;

public class Classic implements Restaurant{

	@Override
	public void menu() {
		System.out.println("Classic Menu ");
		
	}

	@Override
	public void order() {
		System.out.println("Classic Orders");
		
	}

	@Override
	public void bill() {
		System.out.println("Classic Bill");
		
	}
	


}
