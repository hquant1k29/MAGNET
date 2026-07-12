public class GPTCloneBench  {

 public void sort(int[] input)  {
	
    for (int i = 0;
		 i < input.length;
		 i++)  {
		
        for (int j = input.length - 1;
			 j > i;
			 j--)  {
			
            if (input[i] > input[j])  {
				
                int tmp = input[j];
					
                input[j] = input[i];
					
                input[i] = tmp;
					
            
				}
        
			}
    
		}
    System.out.println("Slow sorting is done and the result is:");
		
    for (int i : input)  {
		
        System.out.print(i + ",");
			
        
		}

	}


}