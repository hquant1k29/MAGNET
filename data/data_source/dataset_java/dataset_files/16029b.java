public class GPTCloneBench  {

 public static String myTrim(String input, String list)
 {
	
    StringBuilder output = new StringBuilder();
		
    for(int i=0;
		 i < input.length();
		 i++)
     {
		
        char currentChar = input.charAt(i);
			
        boolean found = false;
			
        for(int k=0;
			 k < list.length();
			 k++)
         {
			
            char targetChar = list.charAt(k);
				
            if(currentChar == targetChar)
             {
				
                found = true;
					
                break;
					
            
				}
        
			}        if(!found)
         {
			
            output.append(currentChar);
				
        
			}
    
		}    return output.toString();
		

	}


}