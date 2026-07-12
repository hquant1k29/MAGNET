public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = Math.max(0, ms);
		
    chars.chars().forEach(c -> pressKey(chars.charAt(c), ms));
		

	}


}