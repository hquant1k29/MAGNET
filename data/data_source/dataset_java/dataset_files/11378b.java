public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        s1 = s1.toLowerCase();
		
        s2 = s2.toLowerCase();
		
        if (s1.length() != s2.length())  {
		
            return false;
			
        
		}
        Map<Character, Integer> map = new HashMap<>();
		
        for (int i = 0;
		 i < s1.length();
		 i++)  {
		
            map.put(s1.charAt(i), map.getOrDefault(s1.charAt(i), 0) + 1);
			
            map.put(s2.charAt(i), map.getOrDefault(s2.charAt(i), 0) - 1);
			
        
		}
        for (char c : map.keySet())  {
		
            if (map.get(c) != 0)  {
			
                return false;
				
            
			}
        
		}
        return true;
		

	}


}