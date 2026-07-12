public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    StringTokenizer tokenizer = new StringTokenizer(input, oldStr, true);
		
    StringBuffer buffer = new StringBuffer();
		
    while (tokenizer.hasMoreTokens())  {
		
        String token = tokenizer.nextToken();
			
        if (token.equals(oldStr))  {
			
            buffer.append(newStr);
				
        
			} else  {
			
            buffer.append(token);
				
        
			}
    
		}
    return buffer.toString();
		

	}


}