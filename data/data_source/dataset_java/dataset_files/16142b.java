public class GPTCloneBench  {

static String shuffle (String txt)  {
	
    if (txt.isEmpty() || txt.length() == 1) return txt;
		
    String left = shuffle(txt.substring(0, txt.length()/2));
		
    String right = shuffle(txt.substring(txt.length()/2));
		
    return Math.random() < 0.5 ? left + right : right + left;
		

	}


}