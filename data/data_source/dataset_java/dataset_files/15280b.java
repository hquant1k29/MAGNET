public class GPTCloneBench  {

 public static String compressBetter2(String str)  {
	
    StringBuilder compressedStr = new StringBuilder("");
		
    int countConsecutive = 1;
		
    if (str != null && str.length () > 0)  {
		
        char prevChar = str.charAt(0);
			
        for (int i = 1;
			 i < str.length;
			 i++)  {
			
            char currentChar = str.charAt(i);
				
            if (currentChar == prevChar)  {
				
                countConsecutive++;
					
            
				} else  {
				
                compressedStr.append(String.valueOf(prevChar) + countConsecutive);
					
                prevChar = currentChar;
					
                countConsecutive = 1;
					
            
				}
        
			}
        compressedStr.append(String.valueOf(prevChar) + countConsecutive);
			
    
		}
    return compressedStr.toString();
		

	}


}