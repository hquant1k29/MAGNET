public class GPTCloneBench  {

static String shuffle (String str)  {
	
    if (str.length () <= 1) return str;
		
    int midpoint = str.length () / 2;
		
    String temp1 = shuffle (str.substring (0, midpoint));
		
    String temp2 = shuffle (str.substring (midpoint));
		
    double toss = Math.random ();
		
    if (toss > 0.5) return temp1 + temp2;
		
    else return temp2 + temp1;
		

	}


}