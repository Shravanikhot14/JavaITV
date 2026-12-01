package generics;

class A<T>
{
	public void printDetails(T t)
	{
		System.out.println(t);
	}
	}

public class Example1 {
	
	public static void main(String[] args) {
		
		A<String> obj= new A<String>();
		obj.printDetails("Welcome");
		
		A<Integer> obj2= new A<Integer>();
		obj2.printDetails(67);
		
	}

}
