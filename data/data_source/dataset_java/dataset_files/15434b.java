public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms < 0 ? 0 : ms;
		
    chars.chars().mapToObj(c -> (char) c).forEach(c -> processKeyStroke(c,ms));
		

	}


}