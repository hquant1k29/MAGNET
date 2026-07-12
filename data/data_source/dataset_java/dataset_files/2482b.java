public class GPTCloneBench  {

 public Object [] tokenizer (String text, String [] divider)  {
	
    List < String > breakdown = new ArrayList < String > ();
		
    for (String s : divider)  {
		
        if (text.contains (s))  {
			
            String [] strSeq = text.split ("\\" + s);
				
            for (String str : strSeq)  {
				
                breakdown.add (str);
					
                if (! breakdown.contains (s))  {
					
                    breakdown.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] newElements = breakdown.toArray ();
		
    return newElements;
		

	} 


}