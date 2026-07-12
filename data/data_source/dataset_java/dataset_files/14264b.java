public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    Set<Character> set1 = new HashSet<>();
		
    Set<Character> set2 = new HashSet<>();
		    for (char c : s1.toCharArray())  {
		
        set1.add(c);
			
    
		}
    for (char c : s2.toCharArray())  {
		
        set2.add(c);
			
    
		}    return set1.equals(set2) && s1.length() == s2.length();
		

	}


}