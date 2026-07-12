public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i < you.length()) sb.append(you.charAt(i));
			
        if(i < me.length()) sb.append(me.charAt(i));
			
    
		}
    return sb.toString();
		

	}


}