public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder outputStr = new StringBuilder();
		
    int startIndex = 0;
		
    int currIndex = input.indexOf(oldStr);
		
    while(currIndex > 0)  {
		
        outputStr.append(input, startIndex, currIndex).append(newStr);
			  
        startIndex = currIndex + oldStr.length();
			
        currIndex = input.indexOf(oldStr, startIndex);
			
    
		}
    outputStr.append(input.substring(startIndex));
		
    return outputStr.toString();
		

	}


}