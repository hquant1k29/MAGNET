public class GPTCloneBench  {

private static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length())
        return false;
		
    int sumOfChars = 0;
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        sumOfChars += s1.toLowerCase().charAt(i);
			
        sumOfChars -= s2.toLowerCase().charAt(i);
			
    
		}
    return sumOfChars == 0;
		

	}


}