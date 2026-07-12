public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    int[] counter = new int[26];
		 
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        counter[s1.charAt(i) - 'a']++;
			
        counter[s2.charAt(i) - 'a']--;
			
    
		}
    for (int count : counter) 
        if (count != 0) return false;
		
    return true;
		

	}


}