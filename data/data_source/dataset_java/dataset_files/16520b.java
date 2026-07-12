public class GPTCloneBench  {

 public static String compressBetter5(String str)  {
	
    StringBuilder compressedStr = new StringBuilder("");
		
    if (str != null && str.length() > 0)  {
		
        char currentChar = str.charAt(0);
			
        int count = 1;
			
        for (int i = 1;
			 i < str.length();
			 i++)  {
			
            if (str.charAt(i) == currentChar)  {
				
                count++;
					
            
				} else  {
				
                compressedStr.append(String.valueOf(currentChar+count));
					
                currentChar = str.charAt(i);
					
                count = 1;
					
            
				}
            
        
			}
        compressedStr.append(String.valueOf(currentChar + count));
			
    
		}
    return compressedStr.toString();
		

	}


}