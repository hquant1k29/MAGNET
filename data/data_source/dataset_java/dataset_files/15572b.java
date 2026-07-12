public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    int countConsecutive = 0;
		
    String compressedString = "";
		
    int i = 0;
		
    while (i < str.length())  {
		
        countConsecutive++;
			
        if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1))  {
			
            compressedString += str.charAt(i) + countConsecutive;
				
            countConsecutive = 0;
				
        
			}
        i++;
			
    
		}
    return compressedString;
		

	}


}