public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder sb = new StringBuilder();
		
    int currIndex = 0;
		
    int startIndex = 0;
		    while (currIndex >= 0)  {
		
        currIndex = input.indexOf(oldStr, startIndex);
			
        if (currIndex > 0)  {
			
            sb.append(input.substring(startIndex, currIndex)).append(newStr);
				
            startIndex = currIndex + oldStr.length();
				
        
			}
        else  {
			
            sb.append(input.substring(startIndex));
				
        
			}
    
		}    return sb.toString();
		

	}


}