public class GPTCloneBench  {

 public static int getHours()  {
	
    boolean hoursNotOk = true;
		
    int hours = 0;
		
    do  {
		
        try  {
			
            System.out.println("Here");
				
            Scanner input = new Scanner(System.in);
				
            hours = (int) input.nextDouble();
				
            if (hours >= 0 && hours <= 24)  {
				
                System.out.println("**hours input accepted**");
					
                hoursNotOk = false;
					
            
				} else  {
				
                System.out.println(", please re-enter the hours again:");
					
            
				}
        
			} catch (Exception e)  {
			
            System.out.println(", please re-enter the hours again:");
				
        
			}
    
		} while (hoursNotOk);
		
    return hours;
		

	}


}