public class GPTCloneBench  {

private static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length())
        return false;
		
    int[] counter = new int['z' - 'a' + 1];
		
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        counter[s1.charAt(i) - 'a']++;
			
        counter[s2.charAt(i) - 'a']--;
			
    
		}
    for (int count : counter)
        if (count != 0)
            return false;
		
    return true;
		

	}


}