public class GPTCloneBench  {

 public static String compressBad (String str)  {
	
    StringBuilder compressedString = new StringBuilder();
		
    char currentChar = 0;
		
    int countConsecutive = 1;
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        currentChar = str.charAt(i);
			
        if (str.charAt(i) == str.charAt(i + 1))  {
			
            countConsecutive++;
				
            if (i == str.length() - 2)  {
				
                compressedString.append(currentChar).append(countConsecutive);
					
            
				}
        
			} else  {
			
            compressedString.append(currentChar).append(countConsecutive);
				
            countConsecutive = 1;
				
            if (i == (str.length() - 2))  {
				
                compressedString.append(str.charAt(i + 1)).append(1);
					
            
				}
        
			}
    
		}
    return compressedString.toString();
		

	}


}