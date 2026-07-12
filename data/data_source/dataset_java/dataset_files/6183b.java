public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length - 1;
		 i ++)  {
		
        int k = i + 1;
			
        int min = input [k];
			
        int j = i;
			
        for (int l = 0;
			 l <= i;
			 l++)  {
			
            if (input[l] < min)  {
				
                min = input[l];
					
                j = l;
					
            
				}
        
			}
        input[j] = input[k];
			
        input[k] = min;
			
    
		}
    System.out.println ("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}