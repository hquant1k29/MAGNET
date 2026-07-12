public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (s1 == null || s2 == null || s1.length() != s2.length())  {
		
        return false;
			
    
		}
    
    int[] table = new int[128];
		
    
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        int c = s1.charAt(i);
			
        table[c]++;
			
    
		}
    
    for (int i = 0;
		 i < s2.length();
		 i++)  {
		
        int c = s2.charAt(i);
			
        table[c]--;
			
        if (table[c] < 0)  {
			
            return false;
				
        
			}
    
		}
    
    return true;
		

	}


}