public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final int daysInMonth[] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0, dayOfWeek = 2;
		
    for (int year = 1900;
		 year <= 2000;
		 ++year)  {
		
        for (int month = 0;
			 month < 12;
			 ++month)  {
			
            if (dayOfWeek == 0 && year > 1900)  {
				
                numOfSundays++;
					
            
				}
            dayOfWeek = (dayOfWeek + daysInMonth[month] + (isLeapYear(year) && month == 1 ? 1 : 0)) % 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}