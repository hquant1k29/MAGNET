public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	    int maxBlockSize = 0;
		
	    int currentBlockSize = 0;
		
	 
	    if (str.length() == 0)  {
		
		return 0;
			
	    
		}
	 
	    for (int i = 0;
		 i < str.length();
		 i++)  {
		
		if (i > 0 && str.charAt(i) == str.charAt(i - 1))  {
			
		    currentBlockSize++;
				
		    if (currentBlockSize > maxBlockSize)  {
				
		        maxBlockSize = currentBlockSize;
					
		    
				}
		
			}
		else  {
			
		    currentBlockSize = 1;
				
		
			}
	    
		}
	 
	    return maxBlockSize;
		

	}


}