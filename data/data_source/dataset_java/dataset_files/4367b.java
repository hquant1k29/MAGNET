public class GPTCloneBench  {

 public Object [] tokenizer (String phrase, String [] delimiters)  {
	
    List < String > component = new ArrayList < String > ();
		
    for (String s : delimiters)  {
		
        if (phrase.contains (s))  {
			
            String [] strUnit = phrase.split ("\\" + s);
				
            for (String str : strUnit)  {
				
                component.add (str);
					
                if (! component.contains (s))  {
					
                    component.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] parts = component.toArray ();
		
    return parts;
		

	} 


}