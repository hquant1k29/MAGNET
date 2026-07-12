public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final int daysInMonth[] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int dayOfWeek = 2;
		
    int numOfSundays = 0;
		
    for (int yr = 1900;
		 yr <= 2000;
		 ++yr)  {
		
        for (int mnth = 0;
			 mnth < 12;
			 ++mnth)  {
			
            if (dayOfWeek == 0 && yr > 1900)  {
				
                numOfSundays++;
					
            
				}
            dayOfWeek = (dayOfWeek + daysInMonth[mnth] + (isLeapYear(yr) && mnth == 1 ? 1 : 0)) % 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}