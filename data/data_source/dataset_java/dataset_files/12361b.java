public class GPTCloneBench  {

public static String [] tokenizer (String text, String [] delims)  {
	
    List<String> tokens = new ArrayList<>();
		
    StringBuilder sb = new StringBuilder();
		
    for (char c : text.toCharArray())  {
		
        if (new String(delims).contains(String.valueOf(c)))  {
			
            if (sb.length() > 0) tokens.add(sb.toString());
				
            tokens.add(String.valueOf(c));
				
            sb.setLength(0);
				
        
			} else  {
			
            sb.append(c);
				
        
			}
    
		}
    if (sb.length() > 0) tokens.add(sb.toString());
		
    return tokens.toArray(new String[0]);
		

	}


}