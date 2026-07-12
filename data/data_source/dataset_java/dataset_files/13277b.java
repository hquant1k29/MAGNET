public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length())  {
		
        return false;
			
    
		} else  {
		
        char[] s1Array = s1.toCharArray();
			
        char[] s2Array = s2.toCharArray();
			
        Arrays.sort(s1Array);
			
        Arrays.sort(s2Array);
			
        return (new String(s1Array).equals(new String(s2Array)));
			
    
		}

	}


}