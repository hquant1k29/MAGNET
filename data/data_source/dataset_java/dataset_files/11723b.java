public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    String[] words = word.toLowerCase().split(" ");
		
    for (int i = 0;
		 i<words.length;
		 i++)  {
		
        words[i] = Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
			
    
		}
    return String.join(" ", words);
		

	}


}