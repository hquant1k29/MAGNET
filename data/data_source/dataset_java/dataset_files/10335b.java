public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    String resultString = "";
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i < you.length()) resultString = resultString + you.charAt(i);
			
        if(i < me.length()) resultString = resultString + me.charAt(i);
			
    
		}
    return resultString;
		

	}


}