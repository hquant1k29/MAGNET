public class GPTCloneBench  {

public static boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length())  {
		
        return false;
			
    
		}
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    int[] count = new int[26];
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        count[s1.charAt(i) - 'a']++;
			
        count[s2.charAt(i) - 'a']--;
			
    
		}
    for (int i: count)  {
		
        if (i != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}