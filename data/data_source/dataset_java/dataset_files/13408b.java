public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    String joinedString = "";
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i<you.length()) joinedString+=you.charAt(i);
			
        if(i<me.length()) joinedString+=me.charAt(i);
			
    
		}
    return joinedString;
		

	}


}