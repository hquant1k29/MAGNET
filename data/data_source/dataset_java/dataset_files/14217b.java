public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int days[] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int dayOfWeek = 1, numOfSundays = 0;
		 
    for (int yr = 1900;
		 yr <= 2000;
		 yr++)  {
		
        for (int mnth = 0;
			 mnth < 12;
			 mnth++)  {
			
            if (dayOfWeek == 7 && yr != 1900)  {
				
                numOfSundays++;
					
            
				}
            dayOfWeek = (dayOfWeek + days[mnth] + (mnth == 1 && isLeapYear(yr) ? 1 : 0)) % 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}