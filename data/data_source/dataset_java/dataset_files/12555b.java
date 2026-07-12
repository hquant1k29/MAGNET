public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    if (a.length() != b.length()) return false;
		    int[] charCount = new int[256];
		
    for (char c : a.toCharArray()) charCount[c]++;
		    for (char c : b.toCharArray())  {
		
        charCount[c]--;
			
        if (charCount[c] < 0) return false;
			
    
		}    return true;
		

	}


}