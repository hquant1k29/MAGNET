public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String pass = "admin";
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        System.out.println("Enter password:");
			
        Scanner input = new Scanner(System.in);
			
        String test = input.nextLine();
			
        if (pass.equals(test))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			} 
    
		}
    System.out.println("Access denied");
		

	}


}