public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	  
    int[] count = new int[256];
		 
    
    for (int i = 0;
		 i < s1.length();
		 i++)   {
		
        count[s1.charAt(i)]++;
			
        count[s2.charAt(i)]--;
			
    
		}
    
    for (int i : count)  {
		
        if (i != 0)  {
			 
            return false;
				
        
			}
    
		}
    
    return true;
		

	}


}