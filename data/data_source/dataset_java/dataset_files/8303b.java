public class GPTCloneBench  {

  public static void main (String [] argv)  {
	
        int counter = 0;
		
        GregorianCalendar gc = new GregorianCalendar();
		
        for (int year = 1901;
		 year <= 2000;
		 year++)  {
		
            for (int month = 1;
			 month <= 12;
			 month++)  {
			
                Date d = gc.getGregorianChange ();
				
                if (d.getDay () == 0)  {
				
                    counter ++;
					
                    System.out.println (String.valueOf (counter) + " " + d);
					
                    System.out.println ("Month Name : " + gc.getDisplayName (Calendar.MONTH, Calendar.SHORT, Locale.US));
					
                
				}
            
			}
        
		}
        System.out.println ("Total sunday in XX century: " + counter);
		

	}


}