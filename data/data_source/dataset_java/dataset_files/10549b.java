public class GPTCloneBench  {

public static boolean isAnagram(String first, String second)  {
	
    if (first.length() != second.length()) return false;
		
    first = first.toLowerCase();
		
    second = second.toLowerCase();
		
    int[] letters = new int[26];
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        letters[first.charAt(i) - 'a']++;
			
        letters[second.charAt(i) - 'a']--;
			
    
		}
    for (int i : letters)
        if (i != 0) return false;
		
    return true;
		

	}


}