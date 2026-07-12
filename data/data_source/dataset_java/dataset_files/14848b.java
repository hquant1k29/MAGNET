public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int dayOfMonth = 1;
		 
    int numOfSundays = 0;
		
    for (int yr = 1900;
		 yr <= 2000;
		 yr++)  {
		
        for (int mnth = 0;
			 mnth < 12;
			 mnth++)  {
			
            if (dayOfMonth == 7)  {
				
                numOfSundays++;
					
            
				}
            dayOfMonth += mnth == 1 && isLeapYear(yr) ? 29 : 30 + mnth % 2;
				
            dayOfMonth %= 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}