public class GPTCloneBench  {

public static boolean isAnagram (String firstInputString, String secondInputString)  {
	
    String lowerCaseStringOne = firstInputString.toLowerCase();
		
    String lowerCaseStringTwo = secondInputString.toLowerCase();
		
    if (lowerCaseStringOne.length() != lowerCaseStringTwo.length())  {
		
        return false;
			
    
		}
    int[] countOfLetter = new int[26];
		
    int mismatchDifference = 0;
		
    for (int index = 0;
		 index < lowerCaseStringOne.length();
		 index++)  {
		
        int lowerCaseStringOneIndex = (int) lowerCaseStringOne.charAt(index) - 97;
			
        if (countOfLetter[lowerCaseStringOneIndex] >= 0)  {
			
            mismatchDifference++;
				
        
			} 
        else  {
			
            mismatchDifference--;
				
        
			}
        countOfLetter[lowerCaseStringOneIndex]++;
			
        int lowerCaseStringTwoIndex = (int) lowerCaseStringTwo.charAt(index) - 97;
			
        if (countOfLetter[lowerCaseStringTwoIndex] <= 0)  {
			
            mismatchDifference++;
				
        
			} 
        else  {
			
            mismatchDifference--;
				
        
			}
        countOfLetter[lowerCaseStringTwoIndex]--;
			
    
		}
    return mismatchDifference == 0;
		

	}


}