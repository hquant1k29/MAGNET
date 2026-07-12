public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length())  {
		
        return false;
			
    
		}    int[] characterCount = new int[26];
		
    s1 = s1.toLowerCase();
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        characterCount[s1.charAt(i) - 97]++;
			
        characterCount[s2.charAt(i) - 97]--;
			
    
		}    for (int i : characterCount)  {
		
        if (i != 0)  {
			
            return false;
				
        
			}
    
		}    return true;
		

	}


}