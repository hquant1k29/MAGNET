public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    
    System.out.println("Enter your username (6 or more characters): ");
		
    String username;
		
    while((username = input.nextLine()).length() < 6)  {
		
        System.out.println("Invalid username. Try again: ");
			
    
		}
    System.out.println("Username accepted: " + username);
		    System.out.println("Enter your age: ");
		
    int age = input.nextInt();
		
    input.nextLine();
		 // consume the \n left by nextInt
    System.out.println("Age accepted: " + age);
		    System.out.println("Enter your sex: ");
		
    String sex = input.nextLine();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}