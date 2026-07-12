public class GPTCloneBench  {

 public static boolean isAnagram(String s1, String s2)  {
	
        s1 = s1.toLowerCase();
		
        s2 = s2.toLowerCase();
		
        int[] letters = new int[26];
		
        for (char c : s1.toCharArray())  {
		
            letters[c - 'a']++;
			
        
		}
        for (char c : s2.toCharArray())  {
		
            letters[c - 'a']--;
			
        
		}
        for (int i : letters)  {
		
            if (i != 0)  {
			
                return false;
				
            
			}
        
		}
        return true;
		

	}


}