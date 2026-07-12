public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    int countConsecutive = 0;
		
    String compressedString = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        countConsecutive++;
			
        if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1))  {
			
            compressedString += str.charAt(i) + countConsecutive;
				
            countConsecutive = 0;
				
        
			}
    
		}
    return compressedString;
		

	}


}