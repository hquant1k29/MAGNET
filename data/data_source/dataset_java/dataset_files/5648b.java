public class GPTCloneBench  {

static String shuffleString (String input)  {
	
    if (input.length () <= 1) return input;
		
    int separator = input.length () / 2;
		
    String first = shuffleString (input.substring (0, separator));
		
    String second = shuffleString (input.substring (separator));
		
    double random = Math.random ();
		
    if (random > 0.5) return first + second;
		
    else return second + first;
		

	}


}