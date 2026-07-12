public class GPTCloneBench  {

static String shuffle (String txt)  {
	
    if (txt.length() <= 1)  {
		return txt;
		}
    int mid = txt.length() / 2;
		
    String tmpA = shuffle(txt.substring(0, mid));
		
    String tmpB = shuffle(txt.substring(mid));
		
    return Math.random() > 0.5 ? tmpA + tmpB : tmpB + tmpA;
		

	}


}