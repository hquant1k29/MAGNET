public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
		  if (input.length() <= 1)  {
		
	    return input;
			
	  
		}
	 
	  int len = input.length();
			  StringBuilder sb = new StringBuilder();
		
	  char prev = input.charAt(0);
		
	  sb.append(prev);
		
	 
	  for (int i = 1;
		 i < len;
		 i++)  {
		
	    char curr = input.charAt(i);
			
	    
	    if (curr != prev)  {
			
	      sb.append(curr);
				
	      prev = curr;
				
	    
			}
	  
		}
	 
	  return sb.toString();
		

	}


}