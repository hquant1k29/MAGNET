public class GPTCloneBench  {

public static String removeAdjacentDuplicates (String input)  {
	
    if (input.length() <= 1)  {
		
        return input;
			
    
		}
    String result = input.substring(0, 1);
		
    for (int i = 1;
		 i < input.length();
		 i++)  {
		
        if (input.charAt(i) != input.charAt(i-1))  {
			
            result += input.charAt(i);
				
        
			}
    
		}
    return result;
		

	}


}