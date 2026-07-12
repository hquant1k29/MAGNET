public class GPTCloneBench  {

 private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		
    for(String w : words)  {
		
        if(w.length() > 0)  {
			
            String modWord = w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase();
				
            sb.append(modWord).append(" ");
				
        
			}
    
		}
    return sb.toString().trim();
		

	}


}