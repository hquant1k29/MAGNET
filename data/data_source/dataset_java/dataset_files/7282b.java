public class GPTCloneBench  {

 public static void main (String [] argv)  {
	
        int counter = 0;
		
        for (int year = 1901;
		 year <= 2000;
		 year++)  {
		
            for (int month = 1;
			 month <= 12;
			 month++)  {
			
                Date d = new GregorianCalendar (year, month - 1, 1).getTime ();
				
                if (d.getDay () == 0)  {
				
                    counter ++;
					
                    System.out.println (String.valueOf (counter) + " " + d);
					
                    System.out.println("Current Month : " + DateFormat.getDateInstance(DateFormat.LONG).format(d));
					
                
				}
            
			}
        
		}
        System.out.println ("Total sunday in XX century: " + counter);
		

	}


}