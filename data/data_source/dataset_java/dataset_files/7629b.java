public class GPTCloneBench  {

 public void sort (int [] input)  {
	
    for (int i = 0;
		
    i < input.length - 1;
		 i ++)  {
		
        int k = i + 1;
			
        int nxtVal = input [k];
			
        int j = i;
			
        while (input [j] > nxtVal && j >= 0)  {
			
            input [j + 1] = input [j];
				
            j--;
				
        
			}
        input [j + 1] = nxtVal;
			
    
		}
    System.out.println ("Medium sorting is done and the result is :");
		
    for (int i : input)  {
		
        System.out.print (i + ",");
			
    
		}

	}


}