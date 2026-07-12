public class GPTCloneBench  {

public static boolean isAnagram(String first, String second)  {
	
	first = first.toLowerCase();
		
	second = second.toLowerCase();
		
	int firstLetterSum = 0, secondLetterSum = 0;
		
	for (char c : first.toCharArray()) {
		
		firstLetterSum += Character.getNumericValue(c);
			
	
		}
	for (char c : second.toCharArray())  {
		
		secondLetterSum += Character.getNumericValue(c);
			
	
		}
	return firstLetterSum == secondLetterSum && first.length() == second.length();
		

	}


}