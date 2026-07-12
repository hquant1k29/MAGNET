public class GPTCloneBench  {

public static void main(String [] args)  {
	
    final int MINIMUM_LENGTH = 6;
		
    String username;
		
    do  {
		
        System.out.println ("Enter your username: ");
			
        username = new Scanner(System.in).nextLine();
			
        if(username.length() < MINIMUM_LENGTH)  {
			
            System.out.println("Username must be at least " + MINIMUM_LENGTH + " characters long. Try again.");
				
        
			}
    
		} while (username.length() < MINIMUM_LENGTH);
		    System.out.println ("Username accepted: " + username);
		
    System.out.println("Enter your age: ");
		
    int age = new Scanner(System.in).nextInt();
		
    System.out.println ("Age accepted: " + age);
		
    System.out.println("Enter your sex: ");
		
    String sex = new Scanner(System.in).nextLine();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}