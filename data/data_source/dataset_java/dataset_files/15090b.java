public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		
    Map<Character, Integer> s1CharCount = new HashMap<>();
		
    Map<Character, Integer> s2CharCount = new HashMap<>();
		
    for (char c : s1.toCharArray())  {
		
        s1CharCount.put(c, s1CharCount.getOrDefault(c, 0) + 1);
			
    
		}
    for (char c : s2.toCharArray())  {
		
        s2CharCount.put(c, s2CharCount.getOrDefault(c, 0) + 1);
			
    
		}
    return s1CharCount.equals(s2CharCount);
		

	}


}