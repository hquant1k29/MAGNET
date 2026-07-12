public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s.isEmpty()) return null;
		
    StringBuilder longest = new StringBuilder(), current = new StringBuilder(s.charAt(0));
		
    for (int i = 1;
		 i < s.length();
		 ++i)  {
		
        if (s.charAt(i) == current.charAt(0)) current.append(s.charAt(i));
			
        else current = new StringBuilder(String.valueOf(s.charAt(i)));
			
        if (current.length() > longest.length()) longest = current;
			
    
		}
    return longest.toString();
		

	}


}