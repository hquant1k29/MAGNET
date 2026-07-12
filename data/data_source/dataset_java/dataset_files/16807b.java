public class GPTCloneBench  {

 public static String myTrim(String input, String list)  {
	
    char[] inputArray = input.toCharArray();
		
    char[] listArray = list.toCharArray();
		
    StringBuilder resultString = new StringBuilder();
		    for (int i = 0;
		 i < inputArray.length;
		 i++)  {
		
        boolean isFound = false;
			
        for (char letter : listArray)  {
			
            if (letter == inputArray[i])  {
				
                isFound = true;
					
                break;
					
            
				}
        
			}
        if (!isFound)  {
			
            resultString.append(inputArray[i]);
				
        
			}    
		}
    return resultString.toString();
		

	}


}