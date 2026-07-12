public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int i = 1;
		 i < input.length;
		 i++)  {
		
        int k = i-1;
			
        int moveValue = input[i];
			        while(k>=0&&input[k] > moveValue)
         {
			
            input[k+1] = input[k];
				
            k--;
				
        
			}
        input[k+1] = moveValue;
			    
		}
    System.out.println("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}