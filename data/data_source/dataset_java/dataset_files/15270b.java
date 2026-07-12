public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s.isEmpty()) return null;
		
    String longest = "", cur = "";
		
    char[] chars = s.toCharArray();
		
    for (char c : chars)  {
		
        if (cur.isEmpty() || cur.charAt(0) == c) cur += c;
			
        else cur = String.valueOf(c);
			
        if (cur.length() > longest.length()) longest = cur;
			
    
		}
    return longest;
		

	}


}