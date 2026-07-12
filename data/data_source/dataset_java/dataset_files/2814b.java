public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int temp = 0;
		
    finish : for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        System.out.println ("I am here");
			
        for (int j = 0;
			
        j < 21;
			 ++ j)  {
			
            if (temp == 0)  {
				
                System.out.println ("j: " + j);
					
                if (j == 1)  {
					
                    temp = j;
						
                    continue finish;
						
                
					}
            
				}
        
			}
    
		}
    System.out.println ("temp = " + temp);
		

	}


}