public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        s1 = s1.toLowerCase();
		
        s2 = s2.toLowerCase();
		
        while (s1.length() > 0)  {
		
            String letter = String.valueOf(s1.charAt(0));
			
            s1 = s1.replace(letter, "");
			
            s2 = s2.replace(letter, "");
			
            if (s1.length() != s2.length())  {
			
                return false;
				
            
			}
        
		}
        return true;
		

	}


}