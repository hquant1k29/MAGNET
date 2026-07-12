public class GPTCloneBench  {

     
 public static String interleave(String you, String me)  {
	
    StringBuilder sb = new StringBuilder();
		
    int i = 0, j = 0;
		
    while (i < you.length() || j < me.length())  {
		
        if (i < you.length()) sb.append(you.charAt(i++));
			
        if (j < me.length()) sb.append(me.charAt(j++));
			
    
		}
    return sb.toString();
		

	}


}