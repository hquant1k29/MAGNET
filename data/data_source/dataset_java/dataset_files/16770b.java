public class GPTCloneBench  {

  public static String join(String delimiter, String... inStr)  {
	
    String result = "";
		
    for(String str : inStr)
        result = result + (str + delimiter);
		
    return result.substring(0, result.length() - delimiter.length());
		

	}


}