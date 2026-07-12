public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    String outputStr = "";
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i<you.length()) outputStr += you.charAt(i);
			
        if(i<me.length()) outputStr += me.charAt(i);
			
    
		}
    return outputStr;
		

	}


}