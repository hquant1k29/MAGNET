public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = Math.max(ms, 0);
		
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        char c = chars.charAt(i);
			
        processKeyStroke(c, ms);
			
    
		}

	}


}