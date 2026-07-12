public class GPTCloneBench  {

 private int sum (Index mainIndex, Index secondaryIndex)  {
	 
    int localSum = 0;
		
    while (mainIndex.index < array.length && secondaryIndex.sign.test (array [mainIndex.index]))  {
		
        mainIndex.index++;
			
    
		}
    if (mainIndex.index < array.length)  {
		
        localSum += array [mainIndex.index++];
			
    
		}
    else  {
		
        int i = secondaryIndex.index;
			
        while (i < array.length && secondaryIndex.sign.test (array [i]))  {
			
            localSum += array [i++];
				
        
			}
    
		}
    return localSum;
		 

	}


}