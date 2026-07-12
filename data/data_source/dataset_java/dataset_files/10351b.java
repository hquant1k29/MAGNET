public class GPTCloneBench  {

static String shuffle (String str)  {
	
    if (str.length() <= 1)  {
		return str;
		}
    String first = shuffle(str.substring(0, str.length()/2));
		
    String second = shuffle(str.substring(str.length()/2));
		
    return Math.random() > 0.5 ? first + second : second + first;
		

	}


}