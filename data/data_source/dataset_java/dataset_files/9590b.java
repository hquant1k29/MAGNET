public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    int[] letterCounts = new int[256];
		 
    char [] s1_arr = s1.toCharArray();
		 
    for (char c : s1_arr)  {
		 
        letterCounts[c]++;
			 
    
		} 
    for (int i = 0;
		 i < s2.length();
		 i++)  {
		 
        int c = (int) s2.charAt(i);
			 
        if (--letterCounts[c] < 0)  {
			 
            return false;
				 
        
			} 
    
		} 
     
    return true;
		 

	}


}