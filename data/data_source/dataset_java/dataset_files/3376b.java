public class GPTCloneBench  {

 public void sort(int[] input)  {
	
    for (int i = 0;
		 i < input.length - 1;
		 i++)  {
		
        for (int j = i + 1;
			 j < input.length;
			 j++)  {
			
            if (input[j] < input[i])  {
				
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