public class GPTCloneBench  {

public static boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length())  {
		
        return false;
			
    
		}
    int[] checker = new int[26];
		
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        checker[s1.charAt(i) - 'a']++;
			
        checker[s2.charAt(i) - 'a']--;
			
    
		}
    for (int i = 0;
		 i < 26;
		 i++)  {
		
        if (checker[i] != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}