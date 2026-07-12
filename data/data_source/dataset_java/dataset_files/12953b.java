public class GPTCloneBench  {

 public static String interleave(String you, String me)  {
	
    int length = Math.max(you.length(), me.length());
		
    StringBuilder result = new StringBuilder(length * 2);
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        if (you.length() > i) result.append(you.charAt(i));
			
        if (me.length() > i) result.append(me.charAt(i));
			
    
		}
    return result.toString();
		

	}


}