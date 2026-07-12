public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder newWord = new StringBuilder();
		
    for (String w : words)  {
		
        newWord.append(w.substring(0, 1).toUpperCase()).append(w.substring(1).toLowerCase()).append(" ");
			
    
		}
    return newWord.toString().trim();
		

	}


}