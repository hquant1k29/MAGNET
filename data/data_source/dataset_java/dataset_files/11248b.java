public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        s1 = s1.toLowerCase();
		
        s2 = s2.toLowerCase();
		
        if (s1.length() != s2.length())  {
		
            return false;
			
        
		}
        return new HashSet<>(Arrays.asList(s1.split(""))).equals(new HashSet<>(Arrays.asList(s2.split(""))));
		

	}


}