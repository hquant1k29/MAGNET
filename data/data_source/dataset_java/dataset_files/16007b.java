public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    int i;
		
    while ((i = input.indexOf(oldStr)) >= 0)  {
		
        input = new StringBuilder(input).replace(i, i + oldStr.length(), newStr).toString();
			
    
		}
    return input;
		

	}


}