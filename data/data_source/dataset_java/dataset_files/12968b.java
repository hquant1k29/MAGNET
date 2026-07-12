public class GPTCloneBench  {

public static String interleave(String you, String me)  {
	
    char [] out = new char [you.length() + me.length()];
		
    int index = 0;
		
    for (int i = 0;
		 i < you.length() || i < me.length();
		 i++)  {
		
        if (i < you.length()) out[index++] = you.charAt(i);
			
        if (i < me.length()) out[index++] = me.charAt(i);
			
    
		}
    return new String(out);
		

	}


}