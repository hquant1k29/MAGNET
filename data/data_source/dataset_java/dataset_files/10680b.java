public class GPTCloneBench  {

public static void main (String [] args)  {
	 
    final int numDaysInMonth [] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0;
		
    for (int year = 1900;
		 year < 2001;
		 year ++)  {
		
        for (int month = 0;
			 month < numDaysInMonth.length;
			 month ++)  {
			
            int dayOfMonth = year + month % 7;
				
            if (dayOfMonth % 7 == 0 && year > 1900)  {
				
                numOfSundays ++;
					
            
				}
            if (month == 1 && isLeapYear(year))  {
				
                dayOfMonth++;
					
            
				}
        
			}	
    
		}
    System.out.println (numOfSundays);
		

	}


}