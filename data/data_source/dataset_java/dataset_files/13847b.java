public class GPTCloneBench  {

public static int singleNumber(int[] nums)  {
	
    int[] count = new int[32];
		
    for (int num : nums)  {
		
        for (int i = 0;
			 i < 32;
			 i++)  {
			
            if (((num >> i) & 1) == 1)  {
				
                count[i]++;
					
            
				}
        
			}
    
		}
    int result = 0;
		
    for (int i = 0;
		 i < 32;
		 i++)  {
		
        if (count[i] % 2 != 0)  {
			
            result += (1 << i);
				
        
			}
    
		}
    return result;
		

	}


}