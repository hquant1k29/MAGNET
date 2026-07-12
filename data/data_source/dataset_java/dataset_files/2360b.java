public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	    int blockSize = 0;
		
	    int maxSize = 0;
		
	 
	    if (str.length() == 0)  {
		
		return 0;
			
	    
		}
	 
	    for (int i = 0;
		 i < str.length();
		 i++)  {
		
		if (i > 0 && str.charAt(i) == str.charAt(i - 1))  {
			
		    blockSize++;
				
		    if (blockSize > maxSize)  {
				
		        maxSize = blockSize;
					
		    
				}
		
			} else  {
			
		    blockSize = 1;
				
		
			}
	    
		}
	    return maxSize;
		

	}


}