public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input)  {
		  String ans = "";
		
	  int n = input.length();
		
	  for (int i=0;
		 i<n;
		 i++)
	   {
		
	  // Picking a character from input String
	  char ch2 = input.charAt(i);
				  // Last character of string isn't compared with its previous
	    if (i == n-1)  {
			
	      ans = ans + ch2;
				
	    
			}
	    else if (input.charAt(i+1) == ch2)  {
			 
	      continue;
				
	    
			}
	    else  {
			
	      ans = ans + ch2;
				
	    
			}
	  
		}
	  return ans;
		

	}


}