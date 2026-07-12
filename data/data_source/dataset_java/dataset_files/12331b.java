public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s == null || s.equals("")) return null;
		
    String longest = "" + s.charAt(0), current = longest;
		
    for (int i = 1;
		 i < s.length();
		 ++i)  {
		
        current = (s.charAt(i) != s.charAt(i - 1)) ? "" + s.charAt(i) : current + s.charAt(i);
			
        if (current.length() > longest.length()) longest = current;
			
    
		}
    return longest;
		

	}


}