public class GPTCloneBench  {

 public static String interleave(String you, String me) {
	
    int length = Math.max(you.length(), me.length());
		
    String result = "";
		
    for(int i = 0;
		 i < length;
		 i++) {
		
        result += i<you.length() ? you.charAt(i) : "";
			
        result += i<me.length() ? me.charAt(i) : "";
			
    
		}
    return result;
		

	}


}