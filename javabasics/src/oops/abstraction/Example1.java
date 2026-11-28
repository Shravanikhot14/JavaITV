package oops.abstraction;

public class Example1 {
	
	public static void main(String[] args) {
		
		ElectronicDevice e=new Digiboard();
		e.start();
		e.precaution();
		
		
		
		ElectronicDevice laptop=new ElectronicDevice() {

			@Override
			public void start() {
				System.out.println("Laptop started");
				
			}
			
		};
		
		laptop.start();
		
	}

}
