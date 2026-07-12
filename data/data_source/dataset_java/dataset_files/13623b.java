public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner kb = new java.util.Scanner(System.in);
		
    System.out.print("Enter Name, Age, BloodGroup, and Height: ");
		
    String name = kb.next();
		
    int age = kb.nextInt();
		
    char bloodGroup = kb.next().charAt(0);
		
    float height = kb.nextFloat();
		
    kb.close();
		
    System.out.format("Name: %s\nAge: %d\nBloodGroup: %s\nHeight: %.2f m\n", name, age, bloodGroup, height);
		

	}


}