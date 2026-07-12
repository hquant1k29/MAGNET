public class GPTCloneBench  {

public static boolean isAnagram(String s1,String s2)  {
	
    int[] alphabet = new int[26];
		
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    for (int i=0;
		 i<s1.length();
		i++)  {
		
        alphabet[s1.charAt(i)-'a']++;
			
        alphabet[s2.charAt(i)-'a']--;
			
    
		}
    for (int i:alphabet)  {
		
      if( i != 0 ) return false;
			
    
		}
    return true;
		

	}


}