package collection;

import java.util.ArrayList;

public class Example2 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(12);
		list.add(34);
		list.add(56);
		list.add(78);
		list.add(90);
		
		System.out.println(list);
		
		System.out.println("================================");
		
		for(Integer i:list)
		{
			System.out.println(i);
		}
		
	    System.out.println("Size:"+list.size());
	    System.out.println("Is empty:"+list.isEmpty());
	    System.out.println("Contains 34:"+list.contains(34));
	    System.out.println("Index of 56:"+list.indexOf(56));
	    System.out.println("Remove 78:"+list.remove(3));
	    System.out.println("After removing 78:"+list);
	    System.out.println("After removing 78, size:"+list.size());
	    System.out.println("get 2nd index:"+list.get(2));
	    System.out.println("last index of 90:"+list.lastIndexOf(90));
	    System.out.println("set 2nd index:"+list.set(2, 100));
	    System.out.println("sublist from 1 to 3:"+list.subList(1, 3));
	    System.out.println("clear the list");
	    list.clear();
	    System.out.println("After clearing the list:"+list);
	    
	}

}
