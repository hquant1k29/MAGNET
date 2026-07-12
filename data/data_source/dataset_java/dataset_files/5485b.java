public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (!Objects.equals(s1.length(), s2.length()))  {
		
        return false;
			
    
		}
    int n = s1.length();
		
    int[] charMap = new int[256];
		    for (int i = 0;
		 i < n;
		 i++)  {
		
        char c1 = s1.charAt(i);
			
        char c2 = s2.charAt(i);
			
        charMap[c1]++;
			
        charMap[c2]--;
			
    
		}    for (int j = 0;
		 j < charMap.length;
		 j++)  {
		
        if (charMap[j] != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}