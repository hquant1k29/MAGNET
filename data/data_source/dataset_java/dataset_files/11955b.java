public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
	if(s1.length() != s2.length()) {
		
		return false;
			
	
		}
	int sum = 0;
		
	for(int i = 0;
		 i < s1.length();
		 i++) {
		
		sum += s1.toLowerCase().charAt(i) - s2.toLowerCase().charAt(i);
			
	
		}
	return sum == 0;
		

	}


}