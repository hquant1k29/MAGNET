public class GPTCloneBench  {

  private int sum (Index mainIndex, Index secondaryIndex)  {
	  
    int localSum = 0;
		 
    int i = mainIndex.index;
		
    while (i < array.length && secondaryIndex.sign.test (array [i]))  {
		
        mainIndex.index ++;
			 
        i++;
			
    
		}
    if (i < array.length) {
		
        localSum += array [mainIndex.index ++];
			 
    
		}
    else  {
		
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