public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    String str = "";
		
    for(String s : inStr)
        str = str + s + delimiter;
		
    return str.substring(0, str.length() - delimiter.length());
		

	}


}