public class GPTCloneBench  {

 public Object [] tokenizer (String sentence, String [] separator)  {
	
    List < String > locations = new ArrayList < String > ();
		
    for (String s : separator)  {
		
        if (sentence.contains (s))  {
			
            String [] splitStr = sentence.split ("\\" + s);
				
            for (String str : splitStr)  {
				
                locations.add (str);
					
                if (! locations.contains (s))  {
					
                    locations.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] newLocations = locations.toArray ();
		
    return newLocations;
		

	} 


}