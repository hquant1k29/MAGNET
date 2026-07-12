public class GPTCloneBench  {

  private int sum (Index mainIndex, Index secondaryIndex)  {
	  
    int localSum = 0;
		 
    boolean found = false;
		
    for (int i = mainIndex.index;
		 i < array.length;
		 i++)  {
		 
        if (secondaryIndex.sign.test (array [i]))  {
			
            mainIndex.index ++;
				 
        
			}
        else  {
			
            found = true;
				
            localSum += array [mainIndex.index ++];
				  
            break;
				 
        
			}
    
		}
    if (!found)  {
		
        for (;
			 secondaryIndex.index < array.length;
			 secondaryIndex.index++)  {
			 
            if (secondaryIndex.sign.test (array [secondaryIndex.index]))  {
				
                localSum += array [secondaryIndex.index];
					 
            
				} 
        
			}
    
		}
    return localSum;
		 

	}


}