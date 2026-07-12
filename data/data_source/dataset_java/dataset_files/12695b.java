public class GPTCloneBench  {

 public static String myTrim(String input, String list)
 {
	
    StringBuilder resultBuilder = new StringBuilder();
		    for(char c : input.toCharArray())
     {
		
        boolean isContained = false;
			
        
        for(int i=0;
			 i < list.length();
			 i++)
         {
			
            if(c == list.charAt(i))
             {
				
                isContained = true;
					
            
				}
        
			}
        
        if(!isContained)
         {
			
            resultBuilder.append(c);
				
        
			}
    
		}
    
    return resultBuilder.toString();
		

	}


}