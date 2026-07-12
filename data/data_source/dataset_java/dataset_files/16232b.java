public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        s1.toLowerCase();
		
        s2.toLowerCase();
		
        if (s1.length() != s2.length())  {
		
            return false;
			
        
		}
        int sum = 0;
		
        for (char c : s1.toCharArray())  {
		
            sum += c;
			
        
		}
        for (char c : s2.toCharArray())  {
		
            sum -= c;
			
        
		}
        return sum == 0;
		

	}


}