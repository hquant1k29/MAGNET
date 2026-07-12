public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length()) return false;
		    int value = 0;
		    for(int i=0;
		 i<s1.length();
		 i++)  {
		
        value = value ^ s1.charAt(i);
			
        value = value ^ s2.charAt(i);
			
    
		}    return value == 0;
		

	}


}