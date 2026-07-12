public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int temp = 0;
		
    done : for (int i = 0;
		
    i < 3;
		 ++ i)  {
		
        System.out.println ("I am here");
			
        for (int j = 0;
			
        j < 10;
			 ++ j)  {
			
            if (temp == 0)  {
				
                System.out.println ("j: " + j);
					
                if (j == 1)  {
					
                    temp = j;
						
                    continue done;
						
                
					}
            
				}
        
			}
    
		}
    System.out.println ("temp = " + temp);
		

	}


}