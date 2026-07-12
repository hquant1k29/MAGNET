public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = Math.abs(ms);
		
    IntStream.range(0, chars.length()).forEach(i -> processKeyStroke(chars.charAt(i), ms));
		

	}


}