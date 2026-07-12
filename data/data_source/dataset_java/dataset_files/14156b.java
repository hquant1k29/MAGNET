public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
		  if (input.length() <= 1)  {
		
	    return input;
			
	  
		}
	 
	  int index = 0;
		
	  char[] inputAsCharArray = input.toCharArray();
		
	  int i = 0;
		
	 
	  while (i < inputAsCharArray.length)  {
		
	 
	    if (index == 0 || (inputAsCharArray[index - 1] != inputAsCharArray[i]))  {
			
	      inputAsCharArray[index] = inputAsCharArray[i];
				
	      index++;
				
	    
			}
	    i++;
			
	  
		}
	  return new String(inputAsCharArray, 0, index);
		

	}


}