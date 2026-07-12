public class GPTCloneBench  {

 private String capitalizer(String word)  {
	
    String[] words = word.split(" ");
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < words.length;
		 i++)  {
		
        Character c = Character.toUpperCase(words[i].charAt(0));
			
        String rest = words[i].substring(1).toLowerCase();
			
        sb.append(c).append(rest).append(" ");
			
    
		}
    return sb.toString().trim();
		

	}


}