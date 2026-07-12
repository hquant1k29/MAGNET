public class GPTCloneBench  {

private static boolean isAnagram(String s1, String s2)  {
	
    if (s1.length() != s2.length())
        return false;
		
    int checkSum = 0;
		
    for (char c : s1.toLowerCase().toCharArray())
        checkSum ^= c;
		
    for (char c : s2.toLowerCase().toCharArray())
        checkSum ^= c;
		
    return checkSum == 0;
		

	}


}