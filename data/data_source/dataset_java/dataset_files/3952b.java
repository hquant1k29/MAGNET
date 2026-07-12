public class GPTCloneBench  {

private int sum (@NotNull
Index mainIndex,@NotNull
Index secondaryIndex)  {
	
    int localSum = 0;
		
    while (secondaryIndex.index < array.length && secondaryIndex.sign.test (array [secondaryIndex.index]))  {
		
        secondaryIndex.index ++;
			
    
		}
    if (secondaryIndex.index < array.length)  {
		
        localSum += array [secondaryIndex.index ++];
			
    
		} else  {
		
        for (;
			 mainIndex.index < array.length;
			 mainIndex.index ++)  {
			
            if (mainIndex.sign.test (array [mainIndex.index]))  {
				
                localSum += array [mainIndex.index];
					
            
				}
        
			}
    
		}
    return localSum;
		

	}


}