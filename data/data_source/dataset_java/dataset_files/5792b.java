public class GPTCloneBench  {

public static String replace (String oldStr, String newStr, String input)  {
	
    String str = "";
		
    int i;
		
    int prev = 0;
		
    while ((i = input.indexOf (oldStr, prev)) >= 0)  {
		
        str = str + input.substring (prev, i) + newStr;
			
        prev = i + oldStr.length ();
			
    
		}
    str = str + input.substring (prev);
		
    return str;
		

	}


}