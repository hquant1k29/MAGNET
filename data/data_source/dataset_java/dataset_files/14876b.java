public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = Math.max(0, ms);
		
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        handleKey(chars.charAt(i), ms);
			
    
		}

	}


}