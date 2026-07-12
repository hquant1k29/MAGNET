public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int days[] =  {
		31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0, dayOfWeek = 1;
		
    for (int year = 1900;
		 year <= 2000;
		 year++)  {
		
        for (int month = 0;
			 month < 12;
			 month++)  {
			
            if (dayOfWeek == 7 && year != 1900)  {
				
                numOfSundays++;
					
            
				}
            dayOfWeek = (dayOfWeek + days[month] + (month == 1 && isLeapYear(year) ? 1 : 0)) % 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}