public class GPTCloneBench  {

 private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        String w = words[i];
			
        if (w.length() > 0)  {
			
            String firstLetter = w.substring(0,1).toUpperCase();
				
            sb.append(firstLetter + w.substring(1).toLowerCase() + " ");
				
        
			}
    
		}
    return sb.toString().trim();
		

	}


}