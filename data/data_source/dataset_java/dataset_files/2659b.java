public class GPTCloneBench  {

public static int count8 (int num)  {
	
    int count = 0;
		
    boolean identified8Twice = false;
		
    while (true)  {
		
        int n = num % 10;
			
        num = num / 10;
			
        if (n == 8)  {
			
            if (identified8Twice)  {
				
                count = count + 2;
					
            
				} else  {
				
                count ++;
					
            
				}
            identified8Twice = true;
				
        
			} else  {
			
            identified8Twice = false;
				
        
			}
        if (num == 0) break;
			
    
		}
    return count;
		

	}


}