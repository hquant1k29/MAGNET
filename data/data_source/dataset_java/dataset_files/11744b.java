public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    String out = "";
		
    for (int i = 0;
		 i < Math.max(you.length(), me.length());
		 i++)  {
		
        if (i < you.length()) out += you.charAt(i);
			
        if (i < me.length()) out += me.charAt(i);
			
    
		}
    return out;
		

	}


}