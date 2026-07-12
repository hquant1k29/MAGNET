public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner kb = new java.util.Scanner(System.in);
		
    System.out.println("Enter info in the format Name Age BloodGroup Height: ");
		
    String name = kb.next();
		
    int age = kb.nextInt();
		
    char bloodGroup = kb.next().charAt(0);
		
    float height = kb.nextFloat();
		
    kb.close();
		
    System.out.println(String.format("Name: %s\nAge: %d\nBloodGroup: %s\nHeight: %.2f m\n", name, age, bloodGroup, height));
		

	}


}