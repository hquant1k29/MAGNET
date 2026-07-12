public class GPTCloneBench  {

public int maxBlock(String str)  {
	
    int max = 0, count = 0;
		
    for( int i = 1;
		 i <= str.length();
		 i++) {
		
        if(i<str.length() && str.charAt(i-1) == str.charAt(i))  {
			
            count++;
				
        
			} else  {
			
            max = Math.max(max, count+1);
				
            count = 0;
				
        
			}
    
		}
    return max;
		

	}


}