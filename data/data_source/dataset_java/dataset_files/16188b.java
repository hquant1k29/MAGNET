public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
	
	  if (input.length() == 0) return "";
		
	 
	  StringBuilder result = new StringBuilder();
		
	  char prev = input.charAt(0);
		
	  result.append(prev);
		
	 
	  for(int i = 1;
		 i < input.length();
		 i++)  {
		
	    char curr = input.charAt(i);
			
	    if (curr != prev)  {
			
	      result.append(curr);
				
	      prev = curr;
				
	    
			}
	  
		}
	 
	  return result.toString();
		

	}


}