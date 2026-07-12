public class GPTCloneBench  {

 public void printSquare (int min, int max)  {
	
    for (int i = min;
		
    i <= max;
		 i ++)  {
		
        for (int j = max;
			
        j >= min;
			 j --)  {
			
            System.out.print (j);
				
        
			}
        for (int k = min;
			
        k < i;
			 k ++)  {
			
            System.out.print (k);
				
        
			}
        System.out.println ();
			
    
		}

	}


}