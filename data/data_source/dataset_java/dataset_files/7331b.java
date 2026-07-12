public class GPTCloneBench  {

static String shuffle (String word)  {
	
    if (word.length() <= 1)  {
		return word;
		}
    int middle = word.length() / 2;
		
    String split_1 = shuffle(word.substring(0, middle));
		
    String split_2 = shuffle(word.substring(middle));
		
    return Math.random() > 0.5 ? split_1 + split_2 : split_2 + split_1;
		

	}


}