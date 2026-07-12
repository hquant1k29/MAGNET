public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    int[] letters = new int[128];
		    for (char c : s1.toCharArray())  {
		
        letters[c]++;
			
    
		}
    for (char c : s2.toCharArray())  {
		
        letters[c]--;
			
    
		}    for (int i : letters)  {
		
        if (i != 0)  {
			
            return false;
				
        
			}
    
		}    return true;
		

	}


}