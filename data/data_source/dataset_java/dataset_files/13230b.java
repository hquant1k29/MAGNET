public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if(s1.length() != s2.length()) return false;
		
    s1 = s1.toLowerCase();
		
    s2 = s2.toLowerCase();
		
    int len = s1.length();
		
    int sum = 0;
		
    for(int i=0;
		 i<len;
		 i++)  {
		
        sum += s1.charAt(i) - s2.charAt(i);
			
    
		}
    return sum == 0;
		

	}


}