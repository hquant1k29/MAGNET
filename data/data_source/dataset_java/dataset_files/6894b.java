public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int temp = 0;
		
    outer: for(int i = 0;
		 i < 3;
		 i++) {
		
        System.out.println("I am here");
			
        for(int f = 0;
			 f < 20;
			 f++) {
			
            System.out.println("j: " + f);
				
            if(f == 1) {
				
                temp = f;
					
                break outer;
					
            
				}
        
			}
    
		}
    System.out.println("Temp = " + temp);
		

	}

}