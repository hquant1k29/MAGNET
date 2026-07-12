public class GPTCloneBench  {

static String removeDuplicates1(String s)  {
	
    Set<Character> letterSet = new LinkedHashSet<>();
		
    for (char c : s.toCharArray())  {
		
        letterSet.add(c);
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (Character character : letterSet)  {
		
        sb.append(character);
			
    
		}
    return sb.toString();
		

	}


}