public class GPTCloneBench  {

public static String center(String str, int len, char padChar)  {
	
    if (str == null || len <= str.length())  {
		
        return str;
			
    
		}
    
    int padding = (len - str.length()) / 2;
		
  
    StringBuilder result = new StringBuilder(len);
		
    result.append(String.valueOf(padChar).repeat(padding)).append(str);
		
    
    while (result.length() < len)  {
		
        result.append(padChar);
			
    
		}
    return result.toString();
		

	}


}