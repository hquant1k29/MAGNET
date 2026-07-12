public class GPTCloneBench  {

boolean isAnagramType3(String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		    int[] charMap = new int[256];
		    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        char c1 = s1.charAt(i);
			
        char c2 = s2.charAt(i);
			        charMap[c1]++;
			
        charMap[c2]--;
			
    
		}    for (int i = 0;
		 i < charMap.length;
		 i++)  {
		
        if (charMap[i] != 0) return false;
			
    
		}    return true;
		

	}


}