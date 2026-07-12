public class GPTCloneBench  {

 public static void bubbleSort(int [] numArray)  {
	
    int n = numArray.length;
		
    int temp = 0;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        for (int j = i+1;
			 j < n;
			 j++)  {
			  
            if (numArray[i] > numArray[j])  {
				 
                temp = numArray[i];
					 
                numArray[i] = numArray[j];
					 
                numArray[j] = temp;
					 
            
				} 
        
			} 
    
		}

	}


}