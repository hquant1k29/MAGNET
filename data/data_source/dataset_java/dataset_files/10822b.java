public class GPTCloneBench  {

 public static String compressBad (String str)  {
	
    StringBuilder compressedString = new StringBuilder();
		
    int countConsecutive = 1;
		
    for (int i = 0;
		 i < str.length() - 1;
		 i++)  {
		
        if (str.charAt(i) == str.charAt(i + 1))  {
			
            countConsecutive++;
				
        
			} else  {
			
            compressedString.append(str.charAt(i)).append(countConsecutive);
				
            countConsecutive = 1;
				
        
			}
    
		}
    compressedString.append(str.charAt(str.length() - 1)).append(countConsecutive);
		
    return compressedString.toString();
		

	}


}