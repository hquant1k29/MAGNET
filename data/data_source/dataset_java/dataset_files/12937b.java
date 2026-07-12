public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    String[] words = word.split(" ");
		
    String result = "";
		
    for (String w : words)  {
		
        result += w.substring(0,1).toUpperCase() + w.substring(1).toLowerCase() + " ";
			
    
		}
    return result.trim();
		

	}


}