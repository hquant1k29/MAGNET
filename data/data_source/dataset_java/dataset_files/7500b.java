public class GPTCloneBench  {

  public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length;
		 i ++)  {
		
        int k = i;
			
        int nxtVal = input [k];
			
        while (input [k - 1] > nxtVal && k>0)  {
			
            input [k] = input [k - 1];
				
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