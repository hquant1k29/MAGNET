public class GPTCloneBench  {

public static int getHours()  {
	
    int hours = -1;
		
    String line;
		
    while (hours < 0)  {
		
        line = console.nextLine();
			
        try  {
			
            hours = Integer.parseInt(line);
				
        
			} catch (Exception e)  {
			
            System.out.println("Invalid input, please re-enter the hours again:");
				
        
			}
    
		}
    System.out.println("**hours input accepted**");
		
    return hours;
		   

	}


}