public class GPTCloneBench  {

public static String [] tokenizer (String text, String [] delims)  {
	
    List<String> result = new ArrayList<>();
		
    int start = 0;
		
    for (int i = 0;
		 i < text.length();
		 i++)  {
		
        for (String delim : delims)  {
			
            if (text.startsWith(delim, i))  {
				
                if (i > start)  {
					
                    result.add(text.substring(start, i));
						
                
					}
                result.add(delim);
					
                i += delim.length() - 1;
					
                start = i + 1;
					
            
				}
        
			}
    
		}
    if (start < text.length())  {
		
        result.add(text.substring(start));
			
    
		}
    return result.toArray(new String[0]);
		

	}


}