public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    if(a.length() != b.length()) return false;
		
    long xor = 0;
		
    for(char c: a.toCharArray()) xor = xor ^ c;
		
    for(char c: b.toCharArray()) xor = xor ^ c;
		
    return xor == 0;
		

	}


}