import java.util.ArrayList;
public class ArrayListDemo {

	public static void main(String[] args) {
		
		// Part 1: Basic ArrayList with Strings
		System.out.println("\n Array List With String \n");
		ArrayList<String> names=new ArrayList<>();
		
		//Adding elements
		names.add("Veena");
		names.add("Vinod");
		names.add("Niranjan");
		System.out.println("After Adding 3 names: " + names);
		System.out.println("Size: " +names.size());

		//Adding at specific index
		names.add(1,"Sanyogita");
		System.out.println("After adding Sanyogita at index 1: " + names);
		
		//Getting element
		System.out.println("Element at index 0:" +names.get(0));
		
		//Updating element
		names.set(0, "Veena Shinde");
		System.out.println("After updating index 0: " +names);
		
		//Removing by index
		names.remove(2);
		System.out.println("After removing index 2: " +names);
		
		//Removing by value
		names.remove("Niranjan");
		System.out.println("After removing 'Niranjan': "+ names);
		
		//Check if contains
		System.out.println("Contains 'Veena'? "+ names.contains("Veena"));
		System.out.println("Contains 'Om'? "+ names.contains("Om"));
		
		//check if empty
		System.out.println("Is empty? " +names.isEmpty());
		
		
		
		// Part 2: Looping through ArrayList
		System.out.println("\n Looping through ArratList\n");
		
		//Method1:For each loop
		System.out.println("For each loop");
		for (String name: names) {
			System.out.println(" - " +name);
		}
		
		//Method 2: Traditional for loop  with index
		System.out.println(" Traditional  for loop");
		for (int i=0; i<names.size(); i++) {
			System.out.println(" Index " +i+": " + names.get(i));
		}
		
		
		//Part 3: ArrayList with object
		System.out.println("\n ArrayList  with Employee Object\n");
		
		
		
		// TODO Auto-generated method stub

	}

}
