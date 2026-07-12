public class GPTCloneBench  {

  private static boolean isPermutation(String a, String b)  {
	
    if (a == null || b == null) 
        return false;
		
 
    if (a.length() != b.length()) 
        return false;
		
 
    int[] chars = new int[256];
		
    for (int i = 0;
		 i < a.length();
		 i++) 
        chars[a.charAt(i)]++;
		
 
    for (int i = 0;
		 i < b.length();
		 i++)  {
		
        int c = (int) b.charAt(i);
			
        if(--chars[c] < 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}