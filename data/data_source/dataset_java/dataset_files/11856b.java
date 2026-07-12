public class GPTCloneBench  {

public static String removeAdjacentDuplicates (String input)  {
	
    if (input == null || input.length () <= 1)  {
		
        return input;
			
    
		}
    char[] chars = input.toCharArray();
		
    StringBuilder sb = new StringBuilder();
		
    char previousChar = chars[0];
		
    sb.append(previousChar);
		    for (int i = 1;
		 i < chars.length;
		 i++)  {
		
        char currentChar = chars[i];
			
        if (currentChar != previousChar )  {
			
            sb.append(currentChar);
				
        
			}
        previousChar = currentChar;
			
    
		}    return sb.toString();
		

	}


}