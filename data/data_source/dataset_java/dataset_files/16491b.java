public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
     Map<Character, Integer> countMap = new LinkedHashMap<>();
		
     for (int i = 0;
		 i < s.length ();
		 i++)  {
		
          char c = s.charAt(i);
			
          countMap.put(c, countMap.getOrDefault(c, 0) + 1);
			
     
		} 
     for (char c : countMap.keySet())  {
		
          if (countMap.get(c) == 1) return c;
			
     
		}
     return '_';
		

	}


}