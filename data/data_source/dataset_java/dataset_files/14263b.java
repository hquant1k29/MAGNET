public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    StringBuilder output = new StringBuilder();
		
    for(int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i < you.length()) output.append(you.charAt(i));
			
        if(i < me.length()) output.append(me.charAt(i));
			
    
		}
    return output.toString();
		

	}


}