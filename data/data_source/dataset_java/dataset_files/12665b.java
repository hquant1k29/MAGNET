public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
	
	  if (input == null || input.isEmpty())  {
		
	    return input;
			
	  
		}	  StringBuilder sb = new StringBuilder();
		
	  char previousChar = input.charAt(0);
		
	  sb.append(previousChar);
			  for (int i = 1;
		 i < input.length();
		 i++)  {
		
	    char currentChar = input.charAt(i);
			
	    if (currentChar != previousChar)
	      sb.append(currentChar);
			
	    previousChar = currentChar;
			
	  
		}	  return sb.toString();
		

	}


}