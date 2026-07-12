public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int numDaysInMonth [] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0;
		
    for (int yr = 1900;
		 yr < 2001;
		 yr ++)  {
		
        for (int mnth = 0;
			 mnth < numDaysInMonth.length;
			 mnth ++)  {
			
            int dayOfMonth = yr + mnth % 7;
				
            if (dayOfMonth % 7 == 0 && yr > 1900)  {
				
                numOfSundays ++;
					
            
				}
            if (mnth == 1 && isLeapYear(yr))  {
				
                dayOfMonth++;
					
            
				}
        
			}	
    
		}
    System.out.println (numOfSundays);
		

	}


}