public class GPTCloneBench  {

public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length - 1;
		 i ++)  {
		
        int k = i;
			
        int nxtVal = input [k + 1];
			
        while (input [k] > nxtVal)  {
			
            input [k + 1] = input [k];
				
            k --;
				
            if (k == -1) break;
				
        
			}
        input [k + 1] = nxtVal;
			
    
		}
    System.out.println ("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}