public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	    int blockSize = 0;
		
	    int maxblockSize = 0;
		
	    char prevChar;
			    if (str.length() == 0)  {
		
		return 0;
			
	    
		}
	    prevChar = str.charAt(0);
		
	    for (int i = 1;
		 i < str.length();
		 i++)  {
		
		if (str.charAt(i) == prevChar)  {
			
		    blockSize++;
				
		    if (blockSize > maxblockSize)  {
				
		        maxblockSize = blockSize;
					
		    
				}
		
			}
		else  {
			
		    blockSize = 0;
				
		
			}
		prevChar = str.charAt(i);
			
	    
		}
	    return maxblockSize + 1;
		

	}


}