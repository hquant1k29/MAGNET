public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	  int maxBlockSize = 0;
		
	  int currentBlockSize = 0;
		
	  char prevChar = str.charAt(0);
		 // take first character as prev
	 
	  if (str.length() == 0)  {
		
	    return 0;
			
	  
		}
	 
	  // traverse the entire string 
	  for (int index = 1;
		 index < str.length();
		 index++)  {
		
	    char currentChar = str.charAt(index);
			
	    // check if current char is same as previous
	    if (prevChar == currentChar)  {
			
	      currentBlockSize++;
				
	      if (currentBlockSize > maxBlockSize)  {
				
		maxBlockSize = currentBlockSize;
					
	      
				}
	    
			} else  {
			
	      currentBlockSize = 0;
				
	    
			}
	    // update prev for next iteration 
	    prevChar = currentChar;
			
	  
		}
	  return (maxBlockSize + 1);
		

	}


}