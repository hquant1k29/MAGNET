public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int i = 0, j = 0, k = 0;
		
    do  {
		
        do  {
			 
            do  {
				
                if (condition1)  {
					
                    System.out.println("Breaking from Loop K and J");
						
                    k = j = 10;
						
                
					} else if (condition2)  {
					
                    System.out.println("Breaking from Loop K, J and I");
						
                    k = j = i = 10;
						
                
					}
                k++;
					
            
				} while (k < 9);
				
            j++;
				
        
			} while (j < 9);
			
        i++;
			
    
		} while (i < 9);
		
    System.out.println ("End of I , J , K");
		

	}


}