public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
	if (one.length() == two.length()) 
	 {
		 
	    char[] firstWord = one.toLowerCase().toCharArray();
			 
	    char[] secondWord = two.toLowerCase().toCharArray();
			 	    int[] word1 = new int[26];
			 
	    int[] word2 = new int[26];
			 	    for(int i = 0;
			 i < firstWord.length;
			 i++) 
	     {
			 
		word1[firstWord[i] - 'a']++;
				 
		word2[secondWord[i] - 'a']++;
				 
	    
			} 	    if(Arrays.equals(word1, word2)) 
	     {
			 
		return true;
				 
	    
			} 
	    return false;
			 
	
		} 

	}


}