public class GPTCloneBench  {

  private static boolean isPermutation(String a, String b)  {
	
    if(a.length() != b.length()) return false;
		
    char[] mapA = new char[26];
		
    char[] mapB = new char[26];
		
    for(int i = 0;
		 i < a.length();
		 i++) {
		
        mapA[a.charAt(i) - 97]++;
			
        mapB[b.charAt(i) - 97]++;
			
    
		}
    for(int j = 0;
		 j < 26;
		 j++) {
		
        if(mapA[j] != mapB[j]) return false;
			
    
		}
    return true;
		

	}


}