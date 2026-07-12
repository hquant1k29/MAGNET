public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
	
	  if (input.length() < 2)  {
		
	    return input;
			
	  
		}	  char[] chars = input.toCharArray();
		
	  int j = 0;
		 // index of the next character to be put in the new string
	 
	  for (int i = 1;
		 i < chars.length;
		 i++)  {
		
	    if (chars[i] != chars[j])  {
			
	      chars[++j] = chars[i];
				
	    
			}
	  
		}
	 
	  return new String(chars, 0, j + 1);
		

	}


}