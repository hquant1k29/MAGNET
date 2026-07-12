public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner io = new Scanner (System.in);
		
    final int acceptableLength = 6;
		
    boolean validInput = false;
		
    String username = "";
		
    do  {
		
        System.out.print ("Please enter a username - must be at least " + acceptableLength + " characters long: ");
			
        username = io.nextLine ();
			
        if (username.length () < acceptableLength)  {
			
            validInput = false;
				
            System.out.println ("The username must be at least " + acceptableLength + " characters long!");
				
        
			} else  {
			
            validInput = true;
				
        
			}
    
		} while (!validInput);
		
    System.out.println ("Username accepted: " + username);
		
    System.out.print ("Please enter your age: ");
		
    int age = io.nextInt ();
		
    System.out.println ("Age accepted: " + age);
		
    System.out.print ("Please enter your sex: ");
		
    String gender = io.nextLine ();
		
    System.out.println ("Sex accepted: " + gender);
		

	}


}