public class GPTCloneBench  {

public static int maxBlock (String str)  {
	
    int maxCounter = 1;
		
    int counter = 1;
		
    if (str.length () == 0)  {
		
        return 0;
			
    
		}
    for (int i = 0;
		
    i < str.length () -1 ;
		 i ++)  {
		
        if (str.charAt (i) == str.charAt (i + 1))  {
			
            counter ++;
				
            if (counter > maxCounter)  {
				
                maxCounter = counter;
					
            
				}
        
			}
        else  {
			
           counter = 1;
				
        
			}
    
		}
    return maxCounter;
		

	}


}