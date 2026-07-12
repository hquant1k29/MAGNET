public class GPTCloneBench  {

public void sort (int [] input)  {
	
    for (int i = 0;
		  
    i < input.length;
		 i ++)  {
		
        for (int j = i + 1;
			 
        j > 0;
			 j--)  {
			
            if (input[i] > input[j])  {
				
                int tmp = input[i];
					
                input[i] = input[j];
					
                input[j] = tmp;
					
            
				}
        
			}
    
		}
    System.out.println ("Slow sorting is done and the result is :");
		
    for (int i=input.length-1;
		 i>=0;
		 i--)  {
		
        System.out.print (input[i] + ",");
			
    
		}

	}


}