public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
	    if (input.length() <= 1)
        return input;
		    StringBuilder output = new StringBuilder();
		
    int j = 0;
		
    while (input.length() - j > 0)  {
		
        int i = j + 1;
			
        char current = input.charAt(j);
			
        while (i < input.length())  {
			
            if (input.charAt(i - 1) != input.charAt(i))  {
				
                current = input.charAt(i);
					
                break;
					
            
				}
            i++;
				
        
			}
        output.append(current);
			
        j = i;
			
    
		}
    return output.toString();
		

	}


}