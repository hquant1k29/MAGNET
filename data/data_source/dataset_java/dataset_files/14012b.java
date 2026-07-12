public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    int[] letters = new int[26];
		
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    if (second.length () != first.length ())
        return false;
		
    for (int i = 0;
		 i < first.length ();
		 i++)
        letters[first.charAt (i) - 'a']++;
		
    for (int i = 0;
		 i < second.length ();
		 i++)
        letters[second.charAt (i) - 'a']--;
		
    for (int i = 0;
		 i < letters.length;
		 i++) 
        if (letters[i] != 0) 
            return false;
		
    return true;
		

	}


}