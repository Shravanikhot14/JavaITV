package collection;

import java.util.ArrayList;

public class Example3 {
	
	public static void main(String[] args) {
		
//		Product p1=new Product(101,"Mobile",2000);
//		System.out.println(p1);
		
		ArrayList<Product> products=new ArrayList<Product>();
		products.add(new Product(101, "Laptop",4500));
		products.add(new Product(102,"Mobile", 2000));
		products.add(new Product(103, "Tablet", 6000));
		products.add(new Product(104, "Desktop", 3500));
		
		System.out.println(products);
		
		for(Product p:products)
		{
//			System.out.println(p);
			
			if(p.getPrice()>3000)
				System.out.println(p);
		}
		
		System.out.println(products.size());
		System.out.println(products.set(0, null));
		System.out.println("Clear list");
		products.clear();
		
		
		
		
	}

}
