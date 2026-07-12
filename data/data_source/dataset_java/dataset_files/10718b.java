public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms <= 0 ? 0 : ms;
		
    for (int i = 0, len = chars.length();
		 i < len;
		 i ++)  {
		
        emulateKeyPress(chars.charAt(i), ms);
			
    
		}

	}


}