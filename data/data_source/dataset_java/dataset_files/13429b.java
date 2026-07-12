public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	 
    first = first.toLowerCase();
		 
    second = second.toLowerCase();
		 
    if (first.length() != second.length()) 
        return false;
		 
    int[] charactersFrequency1 = new int[26];
		 
    int[] charactersFrequency2 = new int[26];
		 
    for (int i = 0;
		 i < first.length();
		 i++) 
     {
		 
        char ch = first.charAt(i);
			 
        charactersFrequency1[ch - 'a']++;
			 
        char c = second.charAt(i);
			 
        charactersFrequency2[c - 'a']++;
			 
    
		} 
    for (int i = 0;
		 i < 26;
		 i++) 
     {
		 
        if (charactersFrequency1[i] != charactersFrequency2[i]) 
            return false;
			 
    
		} 
    return true;
		 

	}


}