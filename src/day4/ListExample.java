package day4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;

public class ListExample {

	public static void main(String[] args) {
		ArrayList<String> fromLocation = new ArrayList<String>();
		
		fromLocation.add("Mumbai");
		fromLocation.add("Dehradun");
		fromLocation.add("Paris");
		System.out.println(fromLocation);
		
		System.out.println("Value at index 0 is: " + fromLocation.get(0));
		
		for(String s:fromLocation) {
			System.out.println(s);
		}
		
		fromLocation.add(0, "Trivandrum");
		System.out.println("Value at index 0 is: " + fromLocation.get(0));
		
		fromLocation.set(0, "Chennai");
		System.out.println("Value at index 0 is: " + fromLocation.get(0));
		
		System.out.println(fromLocation);
		
		
		for(int i=0;i<fromLocation.size();i++) {
			System.out.println(fromLocation.get(i));
		}
		
		Collections.sort(fromLocation);
		for(int i=0;i<fromLocation.size();i++) {
			System.out.println(fromLocation.get(i));
		}
		
		LinkedList<String> menuItems = new LinkedList<String>();
		menuItems.add("Admin");
		menuItems.add("Admin");
		
		System.out.println(menuItems);
		
		HashSet<String> empID = new HashSet<String>();
		empID.add("NGTA_001");
		empID.add("NGTA_002");
		empID.add("NGTA_002");
		System.out.println(empID);
	}
}
