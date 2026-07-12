public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
		  String res = "";
		
	  int i = 0;
		
	  
	  while (i < input.length())  {
		
	      if (i == 0)  {
			
		  res = res + input.charAt(i);
				
		  i++;
				
	      
			} else  {
			
		  if (input.charAt(i) != input.charAt(i-1))  {
				
		      res = res + input.charAt(i);
					 
		  
				}
		  i++;
				
	      
			}
	  
		}
	  return res;
		

	}


}