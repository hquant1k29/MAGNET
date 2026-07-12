public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = new Address ();
		
    address.setSomeCrap (null);
		
    Person person = new Person ();
		
    person.setAddress (address);
		
    long startTime = System.currentTimeMillis ();
		
    for (int i = 0;
		
    i < 1000000;
		 i ++)  {
		
        try  {
			
            if (person.getAddress ().getSomeCrap () != null)  {
				
                System.out.println (person.getAddress ().getSomeCrap ().getCrap ());
					
            
				}
        
			} catch (NullPointerException npe)  {
			
        
			}
    
		}
    long endTime = System.currentTimeMillis ();
		
    System.out.println ((endTime - startTime) / 1000F);
		
    long startTime1 = System.currentTimeMillis ();
		
    for (int i = 0;
		
    i < 1000000;
		 i ++)  {
		
        SomeCrap someCrap = null;
			
        if (person != null && person.getAddress () != null)  {
			
 			someCrap =person.getAddress ().getSomeCrap ();
				
        
			}
        if (someCrap != null)  {
			
            System.out.println (someCrap.getCrap ());
				
        
			}
    
		}
    long endTime1 = System.currentTimeMillis ();
		
    System.out.println ((endTime1 - startTime1) / 1000F);
		

	}


}