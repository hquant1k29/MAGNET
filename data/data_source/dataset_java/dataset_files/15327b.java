public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    HashMap<Character, Boolean> map = new HashMap<>();
		 
    for (int i = 0;
		 i < s.length();
		 i++)  {
		 
        char c = s.charAt(i);
			 
        if (map.containsKey(c)) 
            map.put(c, false);
			 
        else
            map.put(c, true);
			 
    
		} 
    for (int i = 0;
		 i < s.length();
		 i++)  {
		 
        char c = s.charAt(i);
			 
        if (map.get(c)) 
            return c;
			 
    
		} 
    return '_';
		 

	} 


}