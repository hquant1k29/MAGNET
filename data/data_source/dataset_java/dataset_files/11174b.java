public class GPTCloneBench  {

public static String interleave(String you, String me)  {
	
    StringBuilder sb = new StringBuilder();
		
    int i, len = Math.max(you.length(), me.length());
		
    for(i = 0;
		 i < len;
		 i++)  {
		
        sb.append(i < you.length() ? you.charAt(i) : "")
          .append(i < me.length() ? me.charAt(i) : "");
			
    
		}
    return sb.toString();
		

	}


}