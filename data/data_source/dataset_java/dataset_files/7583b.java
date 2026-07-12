public class GPTCloneBench  {

 private int sum (Index mainIndex, Index secondaryIndex)  {
	  
    int localSum = 0;
		 
    if (mainIndex.index < array.length && secondaryIndex.sign.test (array [mainIndex.index]))  {
		 
        mainIndex.index ++;
			 
    
		}
    else  {
		
        localSum += array [mainIndex.index ++];
			 
    
		}
    if (mainIndex.index >= array.length)  {
		 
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