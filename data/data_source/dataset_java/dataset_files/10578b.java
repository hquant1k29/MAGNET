public class GPTCloneBench  {

 public static String myTrim(String input, String list)
 {
	
    StringBuilder trimmedString = new StringBuilder();
		
    for (char letter : input.toCharArray())
     {
		
        if (!list.contains(String.valueOf(letter)))
         {
			
            trimmedString.append(letter);
				
        
			}
    
		}
    return trimmedString.toString();
		

	}


}