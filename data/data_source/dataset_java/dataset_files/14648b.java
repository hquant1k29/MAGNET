public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	  int maxSize = 0;
		
	  int tempCounter = 0;
		
	 
	  if(str.length() == 0) {
		
	    maxSize = 0;
			
	  
		}
	 
	  for(int i = 0;
		 i < str.length() - 1;
		 i++) {
		
	    if(str.charAt(i) == str.charAt(i + 1)) {
			
	      tempCounter++;
				
	      if(tempCounter > maxSize)
		maxSize = tempCounter;
				
	    
			}
	    else
	      tempCounter = 0;
			
	  
		}
	 
	  return maxSize + 1;
		

	}


}