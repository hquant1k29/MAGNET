public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    int counter = 0;
		
    int year = 1901, last_year = 2000;
		
    while (year <= last_year)  {
		
        int month = 1, last_month = 12;
			
        while (month <= last_month)  {
			
            Date d = new GregorianCalendar (year, month - 1, 1).getTime ();
				
            if (d.getDay () == 0)  {
				
                counter ++;
					
                System.out.println (String.valueOf (counter) + " " + d);
					
            
				}
            month ++;
				
        
			}
        year ++;
			
    
		}
    System.out.println ("Total sunday in XX century: " + counter);
		

	}


}