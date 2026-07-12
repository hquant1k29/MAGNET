public class GPTCloneBench  {

private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		
    for (String w : words)  {
		
        sb.append(capitalizeWord(w)).append(" ");
			
    
		}
    return sb.toString().trim();
		

	}


}