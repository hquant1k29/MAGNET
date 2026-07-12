public class GPTCloneBench  {

 public void sort(int[] input)  {
	
    for (int i = 0;
		 i < input.length - 1;
		 i++)  {
		
        for (int j = i + 1;
			 j < input.length;
			 j++)  {
			
            if (input[i] < input[j])  {
				
                int tmp = input[j];
					
                input[j] = input[i];
					
                input[i] = tmp;
					
                
				}
            
			}
        
		}
    System.out.println("Slow sorting is done and the result is:");
		
    for (int i = 0;
		 i < input.length;
		 i++)  {
		
        System.out.print(input[i] + ",");
			
        
		}

	}


}