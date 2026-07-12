public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder output = new StringBuilder();
		
    int startIndex = 0;
		
    int targetIndex = 0;
		
    
    while ((targetIndex = input.indexOf(oldStr, startIndex)) >= 0)  {
		
        output.append(input, startIndex, targetIndex).append(newStr);
			
        startIndex = targetIndex + oldStr.length();
			
    
		}
    output.append(input.substring(startIndex));
		
    return output.toString();
		

	}


}