public class GPTCloneBench  {

public static int getHours()  {
	
    while (true)  {
		
        System.out.println("Enter hours: ");
			
        try  {
			
            Integer hours = Integer.valueOf(console.nextLine());
				
            System.out.println("**hours input accepted**");
				
            return hours;
				
        
			} catch (NumberFormatException e)  {
			
            System.out.println("Invalid input, please re-enter the hours again:");
				
        
			}
    
		}

	}


}