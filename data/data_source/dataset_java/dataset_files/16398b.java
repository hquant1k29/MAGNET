public class GPTCloneBench  {

 public static String longestSequenceOfChar(String given_string) 
 {
	 
    String result = "";
		
    int max_length = 0;
		 
  
    // Traverse through given string 
    for (int i = 0;
		 i < given_string.length();
		 i++)  
     {
		 
        int count = 1;
			 
        String currChar = given_string.charAt(i) + "";
			 
        for (int j = i + 1;
			 j < given_string.length();
			 j++)  
         {
			 
            String nextChar = given_string.charAt(j) + "";
				 
              
            // If characters do not match 
            if (!currChar.equals(nextChar)) 
                break;
				 
                  
            // If characters match 
            count++;
				 
        
			} 
  
        if (count > max_length) 
         {
			 
            max_length = count;
				  
            result = currChar.repeat(count);
				 
        
			} 
    
		} 
  
    return result;
		 

	} 


}