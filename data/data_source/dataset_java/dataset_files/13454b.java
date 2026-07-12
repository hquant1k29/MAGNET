public class GPTCloneBench  {

// Implementation 10
public static boolean isAnagram10(String first, String second)  {
	
    if (first.length() == second.length())  {
		
        HashMap<Character, Integer> map = new HashMap<>();
			
        for (char c : first.toCharArray())  {
			
            map.put(c, map.getOrDefault(c, 0) + 1);
				
        
			}
        for (char c : second.toCharArray())  {
			
            if (!map.containsKey(c) || map.get(c) == 0)  {
				
                return false;
					
            
				}
            map.put(c, map.get(c) - 1);
				
        
			}
        return true;
			
    
		} 
    return false;
		

	}


}