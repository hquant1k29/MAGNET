public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    if (one.length () != two.length ()) return false;
		
    int[] cnt = new int[26];
		
    one = one.toLowerCase();
		
    two = two.toLowerCase();
		
    for (int i = 0;
		 i < one.length ();
		 i++)  {
		
        cnt[one.charAt(i) - 'a']++;
			
        cnt[two.charAt(i) - 'a']--;
			
    
		}
    for (int i : cnt) if (i != 0) return false;
		
    return true;
		

	}


}