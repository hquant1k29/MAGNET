public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int dayOfMonth = 1;
		
    int numOfSundays = 0;
		
    for (int year = 1900;
		 year <= 2000;
		 year++)  {
		
        for (int month = 0;
			 month < 12;
			 month++)  {
			
            if (dayOfMonth == 7)  {
				
                numOfSundays++;
					
            
				}
            dayOfMonth += month == 1 && isLeapYear(year) ? 29 : 30 + month % 2;
				
            dayOfMonth %= 7;
				
        
			}
    
		}
    System.out.println(numOfSundays);
		

	}


}