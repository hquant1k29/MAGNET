public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    StringBuilder out = new StringBuilder();
		
    for(int i=0;
		 i<maxLength;
		 i++)  {
		
        char c = i < you.length() ? you.charAt(i) : ' ';
			
        out.append(c);
			
        char d = i < me.length() ? me.charAt(i) : ' ';
			
        out.append(d);
			
    
		}
    return out.toString();
		

	}


}