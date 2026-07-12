public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    return word.isEmpty() ? "" : 
              Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
		

	}


}