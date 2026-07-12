public class GPTCloneBench  {

public static String interleave(String you, String me)  {
	
    String output = "";
		
    int j = 0;
		
    for (int i = 0;
		 i < you.length() || j < me.length();
		 i++, j++)  {
		
        output += (i < you.length() ? you.charAt(i) : "") + (j < me.length() ? me.charAt(j) : "");
			
    
		}
    return output;
		

	}


}