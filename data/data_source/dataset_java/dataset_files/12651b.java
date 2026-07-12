public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    return word.length() > 0 ? 
        Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase() :
        word;
		

	}


}