public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int j = 0;
		 j < input.length;
		 j++)  {
		
 
        int temp = input[j];
			
        int k = j;
			
 
        while(k > 0 && temp < input[k-1])  {
			
            input[k] = input[k-1];
				
            k--;
				
        
			}
        input[k] = temp;
			
    
		}
    System.out.println("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}