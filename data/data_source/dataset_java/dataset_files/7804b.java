public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scnr = new Scanner (System.in);
		
    final int valid = 6;
		
    String userName;
		
    do  {
		
        System.out.print ("Please enter a user name. Must be at least " + valid + " characters in length: ");
			
        userName = scnr.nextLine ();
			
        if (userName.length () < valid)
            System.out.println ("\nUser name must contain at least " + valid + " characters - please re-enter.\n");
			
    
		} while (userName.length () < valid);
		
    System.out.println ("\nUser name accepted: " + userName);
		
    System.out.print ("\nPlease enter your age: ");
		
    int age = scnr.nextInt ();
		
    System.out.println ("\nAge accepted: " + age);
		
    System.out.print ("\nPlease enter your sex: ");
		
    String gender = scnr.nextLine ();
		
    System.out.println ("\nSex accepted: " + gender);
		

	}


}