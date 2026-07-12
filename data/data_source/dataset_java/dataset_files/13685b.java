public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Address address = new Address();
		
    person.setAddress(address);
		
    long startTime = System.currentTimeMillis();
		
    for (int i = 0;
		 i < 1000000;
		 i++)  {
		
        try  {
			
            if (person.getAddress() != null && address.getSomeCrap() != null && address.getSomeCrap().getCrap() != null)  {
				
                System.out.println(address.getSomeCrap().getCrap());
					
            
				}
            else  {
				
                throw new NullPointerException();
					
            
				}
        
			} catch (NullPointerException npe)  {
			
        
			}
    
		}
    long endTime = System.currentTimeMillis();
		
    System.out.println((endTime - startTime) / 1000F);
		

	}


}