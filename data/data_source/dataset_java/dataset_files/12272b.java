public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		    int xorRes = 0;
		
    for(char c : s1.toCharArray()) xorRes = xorRes ^ c;
		
    for(char c : s2.toCharArray()) xorRes = xorRes ^ c;
		
    
    return xorRes == 0;
		

	}


}