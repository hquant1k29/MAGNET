public class GPTCloneBench  {

 
static String shuffle (String text)  {
	
    if (text.length () <= 1) return text;
		
    int split = text.length () / 2;
		
    String left = shuffle (text.substring (0, split));
		
    String right = shuffle (text.substring (split));
		
    if (Math.random () > 0.5) return left + "" + right;
		 
    else return right + "" + left;
		 

	}


}