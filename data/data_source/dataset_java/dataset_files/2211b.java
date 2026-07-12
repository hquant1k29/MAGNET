public class GPTCloneBench  {

public static boolean isAnagram (String firstInput, String secondInput)  {
	
    String lowerCaseFirstString = firstInput.toLowerCase();
		
    String lowerCaseSecondString = secondInput.toLowerCase();
		
    if (lowerCaseFirstString.length() != lowerCaseSecondString.length())  {
		
        return false;
			
    
		}
    int[] countsOfLetters = new int[26];
		
    int Difference = 0;
		
    for (int i = 0;
		 i < lowerCaseFirstString.length();
		 i++)  {
		
        int lowerCaseFirstStringPosition = (int) lowerCaseFirstString.charAt(i) - 97;
			
        if (countsOfLetters[lowerCaseFirstStringPosition] >= 0)  {
			
            Difference++;
				
        
			} 
        else  {
			
            Difference--;
				
        
			}
        countsOfLetters[lowerCaseFirstStringPosition]++;
			
        int lowerCaseSecondStringPosition = (int) lowerCaseSecondString.charAt(i) - 97;
			
        if (countsOfLetters[lowerCaseSecondStringPosition] <= 0)  {
			
            Difference++;
				
        
			} 
        else  {
			
            Difference--;
				
        
			}
        countsOfLetters[lowerCaseSecondStringPosition]--;
			
    
		}
    return Difference == 0;
		

	}


}