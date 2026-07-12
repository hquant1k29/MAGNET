public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String input) {
	
    int length = input.length();
		
    if (length <= 1)
        return input;
		
        
    char[] charArray = input.toCharArray();
		
    int j = 0;
		    for (int i = 1;
		 i < length;
		 i++)  {
		
        if (charArray[i] != charArray[j])  {
			
            j++;
				
            charArray[j] = charArray[i];
				
        
			}
    
		}
    return new String(charArray, 0, j + 1);
		        

	}


}