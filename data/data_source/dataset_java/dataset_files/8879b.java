public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length - 1;
		 i ++)  {
		
        int k = i;
			
        int nxtVal = input [k + 1];
			
        while (input [k] > nxtVal && k > 0)  {
			
            input [k+1] = input [k];
				
            k --;
				
        
			}
        input [k] = nxtVal;
			
    
		}
    System.out.println ("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}