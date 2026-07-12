public class GPTCloneBench  {

 public static int maxBlock (String s)  {
	
    int maxCount = 0;
		
    for(int i = 0;
		 i < s.length();
		 i++)  {
		
        int count = 1;
			 
        while(i+1 < s.length() && s.charAt(i) == s.charAt(i+1))  {
			
            i++;
				
            count++;
				
        
			}
        maxCount = Math.max(maxCount, count);
			
    
		}
    return maxCount;
		

	}


}