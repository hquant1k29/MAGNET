public class GPTCloneBench  {

public static void main(String[] args)  {
	
    boolean end = false;
		
    for(int i = 0;
		 i < 3 && !end;
		 i++) {
		
        System.out.println("I am here");
			
        for(int j = 0;
			 j < 20;
			 j++) {
			
            if (j == 1) {
				
                System.out.println("j: " + j);
					
                end = true;
					
                break;
					
            
				}
        
			}
    
		}
    System.out.println ("temp = 1");
		

	}


}