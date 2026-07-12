public class GPTCloneBench  {

 public void printSquare (int min, int max)  {
	
    for (int i = min;
		
    i <= max;
		 i ++)  {
		
        for (int j = max - 1;
			
        j >= min;
			 j --)  {
			
            if(j < i)  {
				
                System.out.print (j);
					
            
				} else  {
				
                System.out.print (j + 1);
					
            
				}
        
			}
        System.out.println ();
			
    
		}

	}


}