public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    StringBuilder result = new StringBuilder();
		
    for(int i = 0;
		 i < str.length();
		)  {
		
        char c = str.charAt(i);
			
        int j = i;
			
        while(j < str.length() && str.charAt(j) == c)  {
			
            j++;
				
        
			}
        result.append(c).append(j - i);
			
        i = j;
			
    
		}
    return result.toString();
		

	}


}