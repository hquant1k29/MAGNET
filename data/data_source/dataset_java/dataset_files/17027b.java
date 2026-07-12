public class GPTCloneBench  {

static String shuffle (String letters)  {
	
    if (letters.length() <= 1)  {
		return letters;
		}
    String split1 = shuffle(letters.substring(0, letters.length()/2));
		
    String split2 = shuffle(letters.substring(letters.length()/2));
		
    return Math.random() < 0.5 ? split1 + split2  : split2 + split1;
		

	}


}