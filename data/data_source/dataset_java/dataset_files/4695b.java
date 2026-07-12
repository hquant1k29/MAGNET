public class GPTCloneBench  {

public static void bubbleSort (int [] numArray)  {
	
    int n = numArray.length;
		
    int k;
		
    for (int i = 0;
		
    i < n;
		 i ++)  {
		
        for (int j = 1;
			
        j < (n - i);
			 j ++)  {
			
            if (numArray [j - 1] > numArray [j])  {
				
                k = numArray [j - 1];
					
                numArray [j - 1] = numArray [j];
					
                numArray [j] = k;
					
            
				}
        
			}
    
		}

	}


}