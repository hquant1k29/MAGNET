public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
	
    if (input == null || input.isEmpty())  {
		
        return input;
			
    
		}
    String result = "";
		
    for (int i = 0;
		 i < input.length();
		 i++)  {
		
        if (i == 0)  {
			
            result = String.valueOf(input.charAt(0));
				
            continue;
				
        
			}
        char currentChar = input.charAt(i);
			
        char prevChar = input.charAt(i - 1);
			
        if (currentChar != prevChar)  {
			
            result += currentChar;
				
        
			}
    
		}
    return result;
		

	}


}