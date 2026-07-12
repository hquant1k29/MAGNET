public class GPTCloneBench  {

 
public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		
    int[] letters = new int[1 << 8];
		
    for (char c : s1.toCharArray())  {
		
        letters[c]++;
			
    
		}
    for (char c : s2.toCharArray())  {
		
        if (--letters[c] < 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}