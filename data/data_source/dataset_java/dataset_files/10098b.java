public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int maxLength = Math.max(you.length(), me.length());
		
    String temp = "";
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        if(i < you.length()) temp = temp + you.charAt(i);
			
        if(i < me.length()) temp = temp + me.charAt(i);
			
    
		}
    return temp;
		

	}


}