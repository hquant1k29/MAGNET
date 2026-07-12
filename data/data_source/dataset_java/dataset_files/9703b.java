public class GPTCloneBench  {

//
static boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    int n = s1.length ();
		
    Map<Character, Integer> charMap = new HashMap<>();
		
    for (int i = 0;
		
    i < n;
		 i ++)  {
		
        char c1 = s1.charAt (i);
			
        charMap.putIfAbsent(c1, 0);
			
        charMap.put(c1, charMap.get(c1) + 1);
			
        
        char c2 = s2.charAt (i);
			
        charMap.putIfAbsent(c2, 0);
			
        charMap.put(c2, charMap.get(c2) - 1);
			
    
		}
    for (Integer i: charMap.values())  {
		
        if (i != 0) return false;
			
    
		}
    return true;
		

	}


}