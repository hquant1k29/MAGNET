public class GPTCloneBench  {

 private int sum (Index mainIndex, Index secondaryIndex)  {
	  
    int localSum = 0;
		 
    if (mainIndex.index < array.length)  {
		 
        while (secondaryIndex.sign.test (array [mainIndex.index]))  {
			
            mainIndex.index ++;
				 
        
			}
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