public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s.isEmpty()) return null;
		
    String longest = "", current = "" + s.charAt(0);
		
    for (int i = 1;
		 i < s.length();
		 ++i)  {
		
        current = (s.charAt(i) == s.charAt(i - 1))
                ? current + s.charAt(i) : "" + s.charAt(i);
			
        if (current.length() > longest.length()) longest = current;
			
    
		}
    return longest;
		

	}


}