public class GPTCloneBench  {

public int maxBlock(String str) 
 {
	
    int maxCount = 0;
		
    for(int i=0;
		 i<str.length();
		 i++) 
     {
		
        char target = str.charAt(i);
			
        int count = 0;
			
        while(i+count<str.length() && str.charAt(i+count)==target)
         {
			
            count++;
				
        
			}
        if(count>maxCount) maxCount = count;
			
    
		}
    return maxCount;
		

	}


}