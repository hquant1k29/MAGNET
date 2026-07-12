public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		    Map<Character, Integer> lettersCount = new HashMap<>();
		    for (char c : s1.toCharArray())  {
		
        lettersCount.put(c, lettersCount.getOrDefault(c, 0) + 1);
			
    
		}    for (char c : s2.toCharArray())  {
		
        if (!lettersCount.containsKey(c) || lettersCount.get(c) == 0) return false;
			
        lettersCount.put(c, lettersCount.get(c) - 1);
			
    
		}    return true;
		

	}


}