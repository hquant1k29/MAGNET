public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        if(s1.length() != s2.length())  {
		
            return false;
			
        
		}
        return IntStream.range(0, s1.length())
                .allMatch(i -> s1.toLowerCase().charAt(i) == s2.toLowerCase().charAt(s2.length() - i - 1));
		

	}


}