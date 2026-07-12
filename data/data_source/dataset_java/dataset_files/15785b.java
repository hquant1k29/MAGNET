public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if(s1.length() != s2.length()) return false;
		
    Map<Character, Integer> occurrences = new HashMap<>();
		
    for(int i = 0;
		 i < s1.length();
		 i++)  {
		
        occurrences.put(s1.charAt(i), occurrences.getOrDefault(s1.charAt(i), 0) + 1);
			
        occurrences.put(s2.charAt(i), occurrences.getOrDefault(s2.charAt(i), 0) - 1);
			
    
		}
    for(Integer val : occurrences.values())  {
		
        if(val != 0) return false;
			
    
		}
    return true;
		

	}


}