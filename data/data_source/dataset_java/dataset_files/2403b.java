public class GPTCloneBench  {

public static int maxBlock (String str)  {
	
    int maxCounter = 1;
		
    int counter = 1;
		
    if (str.length () == 0)  {
		
        return 0;
			
    
		}
    int i = 1;
		
    while (i < str.length ())  {
		
        if (str.charAt (i - 1) == str.charAt (i))  {
			
            counter ++;
				
        
			} else  {
			
            if (counter > maxCounter)  {
				
                maxCounter = counter;
					
            
				}
            counter = 1;
				
        
			}
        i++;
			
    
		}
    return Math.max (maxCounter, counter);
		

	}


}