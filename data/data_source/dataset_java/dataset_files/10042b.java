public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s.isEmpty()) return null;
		
    String longest = "" + s.charAt(0), current = longest;
		
    for (int i = 1;
		 i < s.length();
		 i++)  {
		
        if (s.charAt(i) == current.charAt(0)) current += s.charAt(i);
			
        else current = "" + s.charAt(i);
			
        if (current.length() > longest.length()) longest = current;
			
    
		}
    return longest;
		

	}


}