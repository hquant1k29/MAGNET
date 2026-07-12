public class GPTCloneBench  {

 public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuilder output = new StringBuilder();
		
    int prev = 0;
		
    int current = 0;
		    while ((current = input.indexOf(oldStr, prev)) >= 0)  {
		
        output.append(input, prev, current);
			
        output.append(newStr);
			
        prev = current + oldStr.length();
			
    
		}
    output.append(input.substring(prev));
		    return output.toString();
		

	}


}