public class GPTCloneBench  {

static String shuffle (String input)  {
	
    if (input.length() <= 1)  {
		return input;
		}
    String half1 = shuffle(input.substring(0, input.length()/2));
		
    String half2 = shuffle(input.substring(input.length()/2));
		
    return Math.random() < 0.5 ? half1 + half2 : half2 + half1;
		

	}


}