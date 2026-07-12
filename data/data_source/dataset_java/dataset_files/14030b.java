public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Character > characters = new ArrayList < Character > ();
		    for (int c = 'a';
		 c <= 'z';
		 c++)  {
		
        characters.add ((char)c);
			
    
		}
    List < String > allStrings = new ArrayList < String > ();
		
    for (int i = 0;
		 i < characters.size();
		 i++)  {
		
        for (int j = 0;
			 j < characters.size();
			 j++)  {
			
            for (int k = 0;
				 k < characters.size();
				 k++)  {
				
                for (int l = 0;
					 l < characters.size();
					 l++)  {
					
                    String s = "" + characters.get(i) + characters.get(j)
                      + characters.get(k) + characters.get(l);
						
                    allStrings.add(s);
						
                
					}
            
				}
        
			}
    
		}
    System.out.println (allStrings.size ());
		

	}


}