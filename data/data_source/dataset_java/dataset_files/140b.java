public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    String correctPassword = "admin";
		 
    int maxTries = 3;
		 
    boolean success = false;
		 
    Scanner input = new Scanner(System.in);
		 
 
    System.out.print("Insert the admin password: ");
		 
    while (maxTries > 0)  {
		 
        String password = input.nextLine();
			 
        if (!correctPassword.equals(password))  {
			 
            System.out.print("You have " + maxTries + " try(es): ");
				 
            maxTries--;
				 
        
			}else  {
			 
            success = true;
				 
            break;
				 
        
			} 
    
		} 
 
    if (success)  {
		 
        System.out.println("Access granted");
			 
    
		} else  {
		 
        System.out.println("Access denied");
			 
    
		} 

	}


}