public class GPTCloneBench  {

 private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		    for (String w : words)  {
		
        if(w.length() > 0)  {
			
            sb.append(w.substring(0,1).toUpperCase().concat(w.substring(1).toLowerCase())).append(" ");
				
        
			}
    
		}
    return sb.toString().trim();
		

	}


}