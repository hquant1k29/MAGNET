public class GPTCloneBench  {

 public static String[] tokenizer(String text, String[] delims)  {
	
    String[] tokens = new String[delims.length * 2];
		
    int counter = 0;
		
    for (String delim : delims)  {
		
        int index = text.indexOf(delim);
			
        if (index >= 0)  {
			
            String[] splitString = text.split(delim);
				
            tokens[counter] = splitString[0];
				
            counter++;
				
            tokens[counter] = delim;
				
            counter++;
				
            String[] tail = tokenizer(text.substring(index + delim.length()), delims);
				
            for (int i = 0;
				 i < tail.length;
				 i++)  {
				
                tokens[counter] = tail[i];
					
                counter++;
					
            
				}
            return tokens;
				
        
			}
    
		}
    return new String[]  {
		 text 
		};

	}


}