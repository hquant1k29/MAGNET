public class GPTCloneBench  {

 public static String compressBetter8(String str)  {
	
    StringBuilder compressedStr = new StringBuilder();
		
    if (str != null && str.length() > 0)  {
		
        int countConsecutive = 1;
			
        char lastChar = str.charAt(0);
			
        for (int i = 1;
			 i < str.length();
			 i++)  {
			
            if (str.charAt(i) == lastChar)  {
				
                countConsecutive++;
					
            
				} else  {
				
                compressedStr.append(String.valueOf(lastChar) + countConsecutive);
					
                lastChar = str.charAt(i);
					
                countConsecutive = 1;
					
            
				}
        
			}
        compressedStr.append(String.valueOf(lastChar) + countConsecutive);
			
    
		}
    return compressedStr.toString();
		

	}


}