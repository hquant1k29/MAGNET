public class GPTCloneBench  {

  public static void main (String [] argv)  {
	
        int counter = 0;
		
        int year = 1901;
		
        while (year <= 2000)  {
		
            if (new GregorianCalendar (year, 0, 1).getTime ().getDay () == 0)  {
			
                counter ++;
				
                System.out.println (String.valueOf (counter) + " " + year);
				
            
			}
            year ++;
			
        
		}
        System.out.println ("Total sunday in XX century: " + counter);
		

	}


}