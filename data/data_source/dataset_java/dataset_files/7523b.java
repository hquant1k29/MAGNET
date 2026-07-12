public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    
    String username;
		
    do  {
		
        System.out.println("Enter your username (6 or more characters): ");
			
        username = scanner.nextLine();
			
    
		} while(username.length() < 6);
		
    System.out.println("Username accepted: " + username);
		    System.out.println("Enter your age: ");
		
    int age = scanner.nextInt();
		
    scanner.nextLine();
		 // consume the \n left by nextInt
    System.out.println("Age accepted: " + age);
		    System.out.println("Enter your sex: ");
		
    String sex = scanner.nextLine();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}