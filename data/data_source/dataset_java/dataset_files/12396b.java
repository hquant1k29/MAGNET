public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    int countConsecutive = 0;
		
    String compressedString = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        countConsecutive++;
			
        compressedString += (i+1 == str.length() || str.charAt(i) != str.charAt(i + 1)) ? (str.charAt(i) + countConsecutive) : "";
			
        countConsecutive = (i+1 == str.length() || str.charAt(i) != str.charAt(i + 1)) ? 0 : countConsecutive;
			
    
		}
    return compressedString;
		

	}


}