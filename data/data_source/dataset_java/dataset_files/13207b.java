public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    System.out.println("Enter Your Details: ");
		
    String[] tokens = scanner.nextLine().split(" ");
		
    String name = tokens[0];
		
    int age = Integer.parseInt(tokens[1]);
		
    char bloodGroup = tokens[2].charAt(0);
		
    float height = Float.parseFloat(tokens[3]);
		
    scanner.close();
		
    System.out.println("Name: " + name);
		
    System.out.println("Age: " + age);
		
    System.out.println("BloodGroup: " + bloodGroup);
		
    System.out.println("Height: " + height + " m");
		

	}


}