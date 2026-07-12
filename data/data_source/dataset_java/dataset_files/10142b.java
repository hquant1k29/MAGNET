public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms < 0 ? 0 : ms;
		
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        char ch = chars.charAt(i);
			
        processKeyPress(ch, ms);
			
    
		}

	}


}