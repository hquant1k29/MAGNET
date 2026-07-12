public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int i = 0;
		
i < input.length - 1;
		 i ++)  {
		
        int k = i + 1;
			
        int nxtVal = input [k];
			
        for (int j = k;
			 j > 0;
			 j--)  {
			
            input[j] = input[j - 1];
				
            if (input[j - 1] <= nxtVal)  {
				
                input[j] = nxtVal;
					
                break;
					
            
				}
        
			}
    
		}
    System.out.println ("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}