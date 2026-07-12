public class GPTCloneBench  {

 public static String myTrim(String input, String list)  {
	
    char[] inputCharacters = input.toCharArray();
		
    char[] listCharacters = list.toCharArray();
		
    StringBuilder result = new StringBuilder();
		    for (int i = 0;
		 i < inputCharacters.length;
		 i++)  {
		
        boolean isInList = false;
			        for (int j = 0;
			 j < listCharacters.length;
			 j++)  {
			
            if (listCharacters[j] == inputCharacters[i])  {
				
                isInList = true;
					
                break;
					
            
				}
        
			}
        if (!isInList)  {
			
            result.append(inputCharacters[i]);
				
        
			}
    
		}    return result.toString();
		

	}


}