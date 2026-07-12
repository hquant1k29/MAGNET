public class GPTCloneBench  {

private static char findFirstCharacter (String s)  {
	
    int[] freq = new int[256];
		
    for (char c : s.toCharArray()) freq[c]++;
		
    for (char c : s.toCharArray()) if (freq[c] == 1) return c;
		
    return '_';
		

	}


}