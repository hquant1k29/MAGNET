public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner(System.in);
		
    int tryCount = 0;
		
    do  {
		
        System.out.println("Enter password:");
			
        String test = input.nextLine();
			
        if (pass.equals(test))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			} 
        tryCount++;
			
    
		} while (tryCount < 3);
		
    System.out.println("Access denied");
		

	}


}