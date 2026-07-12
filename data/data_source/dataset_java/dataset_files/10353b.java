public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
   LinkedHashMap<Character, Integer> chars = new LinkedHashMap<Character, Integer>();
		
    for (char c : s.toCharArray())  {
		
        chars.put(c, chars.containsKey(c) ? chars.get(c) + 1 : 1);
			 
    
		}
    for (Map.Entry<Character, Integer> charFreq : chars.entrySet()) {
		
        if (charFreq.getValue() == 1) {
			
           return charFreq.getKey();
				
        
			}
    
		}
    return '_';
		

	}


}