public class GPTCloneBench  {

public static void main (String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    final int minLength = 6;
		    System.out.println("Enter your username: ");
		
    String username = sc.nextLine();
		    while (username.length() < minLength)  {
		
        System.out.println("Enter a valid username, it should contains atleast " + minLength + " characters");
			
        System.out.println("Enter again: ");
			
        username = sc.nextLine();
			
    
		}    System.out.println("Username accepted: " + username);
		
    System.out.println("Enter your age: ");
		
    int age = sc.nextInt();
		
    System.out.println("Age accepted: " + age);
		
    sc.nextLine();
		   // consume newline
    System.out.println("Enter your sex: ");
		
    String gender = sc.nextLine();
		
    System.out.println("Sex accepted: " + gender);
		

	}


}