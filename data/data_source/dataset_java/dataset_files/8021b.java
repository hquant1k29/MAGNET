public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
	int maxblockSize = 0;
		
	int blockSize = 0;
		
	
	if(str.length() == 0)  {
		
		return 0;
			
	
		}
	
	for(int i = 0;
		 i < str.length() - 1;
		 i++)  {
		
		if(str.charAt(i) == str.charAt(i + 1))  {
			
			blockSize++;
				
			if(blockSize > maxblockSize)  {
				
				maxblockSize = blockSize;
					
			
				}
		
			} else  {
			
			blockSize = 0;
				
		
			}
	
		}
	
	return maxblockSize + 1;
		

	}


}