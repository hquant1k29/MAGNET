public class GPTCloneBench  {

  private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        if (words[i].length() > 0)  {
			
            char firstL = words[i].toLowerCase().charAt(0);
				
            sb.append(Character.toUpperCase(firstL)).append(words[i].substring(1).toLowerCase()).append(" ");
				
        
			}
    
		}
    return sb.toString().trim();
		

	}


}