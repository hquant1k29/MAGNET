public class GPTCloneBench  {

 
static String shuffle (String text)  {
	
    if (text.length () <= 1) return text;
		
    int split = text.length() / 2;
		
    String firstHalf = shuffle (text.substring(0, split));
		
    String secondHalf = shuffle (text.substring(split));
		
    if (Math.random() > 0.5)
        return firstHalf.concat(secondHalf);
		
    else
        return secondHalf.concat(firstHalf);
		

	}


}