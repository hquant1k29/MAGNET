public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder outputStr = new StringBuilder();
		
    int startIndex = 0;
		
    int findIndex = input.indexOf(oldStr);
		
    while (findIndex >= 0)  {
		
        outputStr.append(input, startIndex, findIndex).append(newStr);
			
        startIndex = findIndex + oldStr.length();
			
        findIndex = input.indexOf(oldStr, startIndex);
			
    
		}
    outputStr.append(input, startIndex, input.length());
		
    return outputStr.toString();
		

	}


}