public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    int i = input.indexOf(oldStr);
		
    if (i < 0) return input;
		
    String prefix = input.substring(0, i);
		
    String postfix = input.substring(i + oldStr.length());
		
    return prefix + newStr + postfix;
		

	}


}