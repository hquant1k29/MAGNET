public class GPTCloneBench  {

 
public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		
    int xor = 0;
		
    for (char c: s1.toCharArray()) xor ^= c;
		
    for (char c: s2.toCharArray()) xor ^= c;
		
    return xor == 0;
		

	}


}