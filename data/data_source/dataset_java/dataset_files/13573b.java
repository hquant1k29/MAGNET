public class GPTCloneBench  {

 private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        char c = words[i].charAt(0);
			
        sb.append(Character.toUpperCase(c)).append(words[i].substring(1).toLowerCase()).append(" ");
			
    
		}
    return sb.toString().trim();
		

	}


}