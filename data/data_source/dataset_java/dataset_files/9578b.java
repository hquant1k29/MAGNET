public class GPTCloneBench  {

public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length - 1;
		 i ++)  {
		
        int nxtVal = input[i+1];
			
        int j = i;
			
        while (j >= 0 && input[j] > nxtVal)  {
			
            input[j+1] = input[j];
				
            j--;
				
        
			}
        input[j+1] = nxtVal;
			
    
		}
    System.out.println("Medium sorting is done and the result is :");
		
    for (int num : input)  {
		
        System.out.print(num + ",");
			
    
		}

	}


}