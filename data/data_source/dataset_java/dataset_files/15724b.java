public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    String out = "";
		
    while (str.length() > 0)  {
		
        char c = str.charAt(0);
			
        out += String.valueOf(c) + str.length() - (str = str.replace("" + c, "")).length();
			
    
		}
    return out;
		

	}


}