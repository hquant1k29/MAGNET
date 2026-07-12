public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String pos = first.toLowerCase();
		
	  String neg = second.toLowerCase();
		
	  if (pos.length() != neg.length())  {
		
	    return false;
			
	  
		}
	  StringBuilder sb = new StringBuilder();
		
	  sb.append(pos);
		
	  for (int i = 0;
		 i < neg.length();
		 i++)  {
		
	    char c = neg.charAt(i);
			
	    if (sb.indexOf(String.valueOf(c)) == -1)  {
			
	      return false;
				
	    
			}
	    else  {
			
	      sb.deleteCharAt(sb.indexOf(String.valueOf(c)));
				
	    
			}
	  
		}
	  return true;
		

	}


}