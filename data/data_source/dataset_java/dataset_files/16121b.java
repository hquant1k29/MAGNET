public class GPTCloneBench  {

static String shuffle (String t)  {
	
    if (t.length() <= 1)  {
		return t;
		}
    String one = shuffle(t.substring(0, t.length()/2));
		
    String two = shuffle(t.substring(t.length()/2));
		
    return Math.random() > 0.5 ? one + two: two + one;
		

	}


}