public class GPTCloneBench  {

private static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length()) 
        return false;
		
    int[] counter = new int[256];
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        counter[s1.toLowerCase().charAt(i)]++;
			
        counter[s2.toLowerCase().charAt(i)]--;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        if(counter[i] != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}