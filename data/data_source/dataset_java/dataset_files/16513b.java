public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    if(str == null || str.isEmpty()) return str;
		
    String compressedString = "";
		
    int counter = 1;
		
    for(int i = 1;
		 i < str.length();
		 i++)  {
		
        if(str.charAt(i-1) == str.charAt(i))
            counter++;
			
        else  {
			
            compressedString += str.charAt(i-1) + Integer.toString(counter);
				
            counter = 1;
				
        
			}
    
		}
    return compressedString;
		

	}


}