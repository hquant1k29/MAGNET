public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms < 0 ? 0 : ms;
		
    chars.chars().forEach(c -> simulateKeyStroke((char)c, ms));
		

	}


}