public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder sb = new StringBuilder();
		
    int startIndex = 0;
		
    int currIndex = 0;
		    while ((currIndex = input.indexOf(oldStr, startIndex)) >= 0)  {
		
        sb.append(input, startIndex, currIndex).append(newStr);
			
        startIndex = currIndex + oldStr.length();
			
    
		}
    sb.append(input.substring(startIndex));
		
    return sb.toString();
		

	}


}