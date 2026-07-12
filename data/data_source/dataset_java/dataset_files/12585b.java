public class GPTCloneBench  {

  private static boolean isPermutation(String a, String b)  {
	
    if (a == null || b == null || a.length() != b.length()) {
		
        return false;
			
    
		}
    char[] aArr = a.toCharArray();
		
    int[] charCounter = new int[26];
		
    for (char c : aArr) {
		
        charCounter[c - 'a']++;
			
    
		}
    for (int i = 0;
		 i < b.length();
		 i++) {
		
        int c = b.charAt(i) - 'a';
			
        charCounter[c]--;
			
        if (charCounter[c] < 0) {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}