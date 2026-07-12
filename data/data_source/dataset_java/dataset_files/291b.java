public class GPTCloneBench  {

public static void bubbleSort (int [] numArray)  {
	
    int length = numArray.length;
		
    int tempVal;
		
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        for (int j = 1;
			
        j < (length - i);
			 j ++)  {
			
            if (numArray [j - 1] > numArray [j])  {
				
                tempVal = numArray [j - 1];
					
                numArray [j - 1] = numArray [j];
					
                numArray [j] = tempVal;
					
            
				}
        
			}
    
		}

	}


}