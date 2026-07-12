public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    int i;
		
    while ((i = input.indexOf(oldStr)) != -1)  {
		
        input = input.substring(0, i) + newStr + input.substring(i + oldStr.length());
			
    
		}
    return input;
		

	}


}