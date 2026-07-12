public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    final int acceptedLength = 6;
		
    int usernameLength;
		
    String username;
		
    do  {
		
        System.out.print("Please enter a username - must be at least " + acceptedLength + " characters long: ");
			
        username = scan.nextLine ();
			
        usernameLength = username.length ();
			
        if (usernameLength < acceptedLength)  {
			
            System.out.println("The username must be at least " + acceptedLength + " characters long!");
				
        
			}
    
		} while (usernameLength < acceptedLength);
		
    System.out.println("Username accepted: " + username);
		
    System.out.print("Please enter your age: ");
		
    int age = scan.nextInt ();
		
    System.out.println("Age accepted: " + age);
		
    System.out.print("Please enter your sex: ");
		
    String sex = scan.nextLine ();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}