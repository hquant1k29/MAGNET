public class GPTCloneBench  {

  private static boolean isPermutation (String a, String b)  {
	
    if (a == null || b == null)  {
		
        return false;
			
    
		}
    int aLength = a.length();
		
    int bLength = b.length();
		
    if (aLength != bLength)  {
		
        return false;
			
    
		}
    char[] aChars = a.toCharArray();
		
    int[] charCount = new int[26];
		
    for (char c : aChars)  {
		
        charCount[c - 'a']++;
			
    
		}
    for (int i = 0;
		 i < bLength;
		 i++)  {
		
        int c = b.charAt(i) - 'a';
			
        charCount[c]--;
			
        if (charCount[c] < 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}