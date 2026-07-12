public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		    StringBuilder sb = new StringBuilder(s2);
		    for (char c : s1.toCharArray())  {
		
        int index = sb.indexOf(String.valueOf(c));
			        if (index != -1)  {
			
            sb.deleteCharAt(index);
				
        
			} else  {
			
            return false;
				
        
			}
    
		}    return sb.length() == 0;
		

	}


}