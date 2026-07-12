public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms < 0 ? 0 : ms;
		
    for (char c : chars.toString().toCharArray())  {
		
        performKeyStroke(c, ms);
			
    
		}

	}


}