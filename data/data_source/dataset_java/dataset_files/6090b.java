public class GPTCloneBench  {

public static int getHours ()  {
	
    int hours = 0;
		
    boolean hoursNotOk = true;
		
    do  {
		
        try  {
			
            hours = console.nextInt ();
				
            hoursNotOk = false;
				
        
			} catch (Exception e)  {
			
            console.nextLine ();
				
            System.out.println ("Here, please re-enter the hours again:");
				
        
			}
    
		} while (hoursNotOk);
		
    System.out.println ("**hours input accepted**");
		
    return hours;
		

	}


}