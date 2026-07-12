public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    int i = input.indexOf(oldStr);
		
    if (i < 0) return input;
		
    char[] inputChars = input.toCharArray();
		
    StringBuilder sb = new StringBuilder(input.length() + newStr.length() - oldStr.length());
		
    sb.append(inputChars, 0, i).append(newStr)
      .append(inputChars, i + oldStr.length(), inputChars.length - i - oldStr.length());
		
    return sb.toString();
		

	}


}