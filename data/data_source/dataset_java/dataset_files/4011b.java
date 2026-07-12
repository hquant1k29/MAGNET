public class GPTCloneBench  {

 public Object [] tokenizer (String word, String [] delimeters)  {
	 
    List < String > segment = new ArrayList < String > ();
		
    for (String s : delimeters)  {
		
        if (word.contains (s))  {
			
            String [] strPart = word.split ("\\" + s);
				
            for (String str : strPart)  {
				
                segment.add (str);
					
                if (! segment.contains (s))  {
					
                    segment.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] elements = segment.toArray ();
		
    return elements;
		

	} 


}