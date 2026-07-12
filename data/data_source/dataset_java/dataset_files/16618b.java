public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    String output = "";
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i < you.length()) output += you.charAt(i);
			
        if(i < me.length()) output += me.charAt(i);
			
    
		}
    return output;
		

	}


}