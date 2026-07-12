public class GPTCloneBench  {

public static int getHours()  {
	
    Integer hours = null;
		
    while (hours == null)  {
		
        try  {
			
            hours = console.nextInt();
				
            System.out.println("**hours input accepted**");
				
        
			} catch (Exception e)  {
			
            console.nextLine();
				
            System.out.println("Invalid input, please re-enter the hours again:");
				
        
			}
    
		}
    return hours;
		

	}


}