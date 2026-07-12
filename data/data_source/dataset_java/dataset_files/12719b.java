public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    String pass = "admin";
		
    int tryCount = 0;
		
    while (tryCount < 3)  {
		
        System.out.print("Enter password: ");
			
        String test = input.nextLine();
			
        if (pass.equals(test))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			}
        tryCount++;
			
    
		}
    System.out.println("Access denied");
		

	}


}