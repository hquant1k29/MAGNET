public class GPTCloneBench  {

public static String replace (String oldStr, String newStr, String input)  {
	
    StringBuffer sb = new StringBuffer ();
		
    int x;
		
    int prev = 0;
		
    while ((x = input.indexOf (oldStr, prev)) >= 0)  {
		
        sb.append (input.substring (prev, x)).append (newStr);
			
        prev = x + oldStr.length ();
			
    
		}
    sb.append (input.substring (prev));
		
    return sb.toString ();
		

	}


}