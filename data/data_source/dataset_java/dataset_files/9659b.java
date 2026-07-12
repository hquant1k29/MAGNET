public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    
    Map<Character, Integer> charMap1 = new HashMap<>();
		  
    for (char c : s1.toCharArray())  {
		  
        charMap1.put(c, charMap1.containsKey(c) ? charMap1.get(c) + 1 : 1);
			  
    
		}
    Map<Character, Integer> charMap2 = new HashMap<>();
		  
    for (char c : s2.toCharArray())  {
		  
        charMap2.put(c, charMap2.containsKey(c) ? charMap2.get(c) + 1 : 1);
			  
    
		}
  
    return charMap1.equals(charMap2);
		

	}


}