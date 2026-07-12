public class GPTCloneBench  {

public static int count8 (int num)  {
	
    int count = 0;
		
    boolean spottedDouble8 = false;
		
    while (true)  {
		
        int n = num % 10;
			
        num = num / 10;
			
        if (n == 8)  {
			
            if (spottedDouble8)  {
				
                count = count + 2;
					
            
				} else  {
				
                count ++;
					
            
				}
            spottedDouble8 = true;
				
        
			} else  {
			
            spottedDouble8 = false;
				
        
			}
        if (num == 0) break;
			
    
		}
    return count;
		

	}


}