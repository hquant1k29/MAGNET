public class GPTCloneBench  {

 
public static boolean isAnagram(String s1, String s2)  {
	
    Map<Character, Integer> map = new HashMap<>();
		
    for (char c : s1.toCharArray())  {
		
        map.put(c, map.getOrDefault(c, 0) + 1);
			
    
		}
    for (char c : s2.toCharArray())  {
		
        if (!map.containsKey(c))  {
			
            return false;
				
        
			}
        if (map.get(c) == 1)  {
			
            map.remove(c);
				
        
			} else  {
			
            map.put(c, map.get(c) - 1);
				
        
			}
    
		}
    return map.isEmpty();
		

	}


}