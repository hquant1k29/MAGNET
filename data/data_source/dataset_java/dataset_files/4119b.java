public class GPTCloneBench  {

 public Object [] tokenizer (String phrase, String [] delimiters)  {
	
    List < String > elements = new ArrayList < String > ();
		
    for (String s : delimiters)  {
		
        if (phrase.contains (s))  {
			
            String [] splitResult = phrase.split ("\\" + s);
				
            for (String str : splitResult)  {
				
                elements.add (str);
					
                if (! elements.contains (s))  {
					
                    elements.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] value = elements.toArray ();
		
    return value;
		

	} 


}