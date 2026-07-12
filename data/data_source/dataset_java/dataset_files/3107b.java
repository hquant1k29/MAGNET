public class GPTCloneBench  {

 public Object [] tokenizer (String content, String [] markers)  {
	
    List < String > segments = new ArrayList < String > ();
		
    for (String s : markers)  {
		
        if (content.contains (s))  {
			
            String [] splitSp = content.split ("\\" + s);
				
            for (String str : splitSp)  {
				
                segments.add (str);
					
                if (! segments.contains (s))  {
					
                    segments.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] newSegments = segments.toArray ();
		
    return newSegments;
		

	}


}