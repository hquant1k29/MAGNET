public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String password = "admin";
		
    Scanner input = new Scanner(System.in);
		
    for(int trial=0;
		 trial<3;
		 trial++) {
		
        System.out.println("Enter password: ");
			
        String guess = input.nextLine();
			
        if(guess.equals(password)) {
			
            System.out.println("Access granted");
				
            return;
				
        
			}
    
		}
    System.out.println("Access denied");
		

	}


}