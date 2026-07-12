public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
	if(s1.length() != s2.length()) {
		
		return false;
			
	
		}
	int sum1 = 0, sum2 = 0;
		
	for(char c : s1.toLowerCase().toCharArray()) {
		
		sum1 += c;
			
	
		}
	for(char c : s2.toLowerCase().toCharArray()) {
		
		sum2 += c;
			
	
		}
	return sum1 == sum2;
		

	}


}