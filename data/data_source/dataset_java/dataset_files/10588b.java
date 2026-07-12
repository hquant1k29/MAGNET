public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder outputStr = new StringBuilder();
		
    int startIndex = 0;
		
    int endIndex = input.indexOf(oldStr);
		
    while(endIndex >= 0)  {
		
        outputStr.append(input, startIndex, endIndex).append(newStr);
			  
        startIndex = endIndex + oldStr.length();
			
        endIndex = input.indexOf(oldStr, startIndex);
			
    
		}
    outputStr.append(input, startIndex, input.length());
		
    return outputStr.toString();
		

	}


}