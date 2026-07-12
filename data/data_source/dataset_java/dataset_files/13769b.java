public class GPTCloneBench  {

static String shuffle (String s)  {
	
    if (s.length() <= 1)  {
		return s;
		}
    String portion1 = shuffle(s.substring(0, s.length()/2));
		
    String portion2 = shuffle(s.substring(s.length()/2));
		
    return Math.random() < 0.5 ? portion1 + portion2 : portion2 + portion1;
		

	}


}