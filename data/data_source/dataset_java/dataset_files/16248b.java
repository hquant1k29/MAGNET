public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    char c = 'a';
		
    List < Character > characters = new ArrayList < Character > ();
		
    while(c <= 'z') {
		
        characters.add (c);
			
        c++;
			
    
		}    List < String > allStrings = new ArrayList < String > ();
		
    for(int i=0;
		 i<characters.size();
		 i++) {
		
        for(int j=0;
			 j<characters.size();
			 j++) {
			
            for(int k=0;
				 k<characters.size();
				 k++) {
				
                for(int l=0;
					 l<characters.size();
					 l++) {
					
                    String s = characters.get(i).toString() + characters.get(j).toString()+
                      characters.get(k).toString() + characters.get(l).toString();
						
                    allStrings.add(s);
						
                
					}
            
				}
        
			}
    
		}
    System.out.println (allStrings.size ());
		

	}


}