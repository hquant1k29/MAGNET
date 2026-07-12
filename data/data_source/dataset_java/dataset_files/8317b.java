public class GPTCloneBench  {

  public static void main (String [] argv)  {
	
        int counter = 0;
		
        for (int year = 1901, lastYear = 2000;
		 year <= lastYear;
		 year++)  {
		
            for (int month = 1;
			 month <= 12;
			 month++)  {
			
                Calendar cal = new GregorianCalendar(year, month-1, 1);
				
                Date date = cal.getTime();
				
                if (date.getDay() == 0)  {
				
                    counter++;
					
                    System.out.println(String.valueOf(counter) + " -- "+ date + " at month : " + cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
					
                
				} 
            
			}
        
		}
        System.out.println("Total sunday in XX century: " + counter);
		

	}


}