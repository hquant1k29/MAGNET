public class GPTCloneBench  {

 public Object [] tokenizer (String entry, String [] separators)  {
	
    List < String > group = new ArrayList < String > ();
		
    for (String s : separators)  {
		
        if (entry.contains (s))  {
			
            String [] strSet = entry.split ("\\" + s);
				
            for (String str : strSet)  {
				
                group.add (str);
					
                if (! group.contains (s))  {
					
                    group.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] dividedValues = group.toArray ();
		
    return dividedValues;
		

	} 


}