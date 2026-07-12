public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    String compressedString = "";
		
    for(int i = 0;
		 i < str.length();
		 i++)  {
		
        int count = 1;
			
        while(i < str.length() - 1 && str.charAt(i) == str.charAt(i+1))  {
			
            i++;
				
            count++;
				
        
			}
        compressedString += str.charAt(i) + String.valueOf(count);
			
    
		}
    return compressedString;
		

	}


}