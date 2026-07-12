public class GPTCloneBench  {

 private static char findFirstCharacter(String s)  {
	
    char[] arr = s.toCharArray();
		
    Map<Character, Integer> map = new HashMap<>();
		
    for(char c : arr) {
		
        map.put(c, map.getOrDefault(c, 0) + 1);
			
    
		}
    for(char c : arr) {
		
        if(map.get(c) == 1) return c;
			
    
		}
    return '_';
		

	}


}