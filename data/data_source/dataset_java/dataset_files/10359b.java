public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    String compressedString = "";
		
    for (int i = 0, count = 1;
		 i < str.length();
		 i++)  {
		
        if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1))  {
			
            count++;
				
        
			} else  {
			
            compressedString += String.format("%c%d", str.charAt(i), count);
				
            count = 1;
				
        
			}
    
		}
    return compressedString;
		

	}


}