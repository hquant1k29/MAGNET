public class GPTCloneBench  {

public int maxBlock(String str) 
 {
	
    int maxCount = 0;
		
    for(int i=0;
		 i<str.length();
		 i++) 
     {
		
        int count = 1;
			
        while(i+1<str.length() && str.charAt(i+1)==str.charAt(i))
         {
			
            count++;
				
            i++;
				
        
			}
        maxCount = Math.max(maxCount, count);
			
    
		}
    return maxCount;
		

	}


}