public class GPTCloneBench  {

  public static void main(String[] args)  {
	       
    Address address = new Address();
		
    person.setAddress(address);
		
    long startTime = System.currentTimeMillis();
		
    for (int i = 0;
		 i < 1000000;
		 i++)  {
		
        if (person != null && address != null)  {
			
            SomeCrap someCrap = address.getSomeCrap();
				
            if (someCrap != null && someCrap.getCrap() != null)  {
				
                System.out.println(someCrap.getCrap());
					 
            
				} 
        
			}
    
		}
    long endTime = System.currentTimeMillis();
		
    System.out.println((endTime - startTime) / 1000F);
		    

	}


}