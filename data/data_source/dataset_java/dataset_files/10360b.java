public class GPTCloneBench  {

  public static void main (String [] argv)  {
	
        int counter = 0;
		
        for (int year = 1901;
		 year <= 2000;
		 year++)  {
		
            for (int month = 1;
			 month <= 12;
			 month++)  {
			
                GregorianCalendar cal = new GregorianCalendar (year, month - 1, 1);
				
                Date d = cal.getTime ();
				
                if (d.getDay () == 0)  {
				
                    counter ++;
					
                    System.out.println (String.valueOf (counter) + " " + cal.getTime ());
					
                    System.out.println ("Month: " + cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
					
                
				}
            
			}
        
		}
        System.out.println ("Total sunday in XX century: " + counter);
		

	}


}