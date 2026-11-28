package oops.abstraction;

public class C implements I1,I2{

	@Override
	public void add(int a, int b) {
		System.out.println(a+b);
		
	}

	@Override
	public void sub(int a, int b) {
		System.out.println(a-b);
		
	}
	
	

}
