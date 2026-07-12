public class GPTCloneBench  {

 public static String compressBad (String str)  {
	
    StringBuilder compressedString = new StringBuilder();
		
    int countConsecutive = 1;
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        if (i < str.length () - 1 && str.charAt(i) == str.charAt(i + 1))  {
			
            countConsecutive++;
				
        
			} else  {
			
            compressedString.append(str.charAt(i)).append(countConsecutive);
				
            countConsecutive = 1;
				
            if (i == (str.length()-2))  {
				
                compressedString.append(str.charAt(i + 1)).append(1);
					
            
				}
        
			}
    
		}
    return compressedString.toString();
		

	}


}