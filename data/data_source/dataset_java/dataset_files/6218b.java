public class GPTCloneBench  {

 public static void duplication() {
	
    int max = 100;
		
    int min = 1;
		
    Random rand = new Random();
		
    int[] all = new int[20];
		
    int counter = 0;
		
    while (counter < 20)  {
		
        int randomNum = rand.nextInt((max - min) + 1) + min;
			
        boolean isFound = false;
			
        for(int i = 0;
			 i < all.length;
			 i++) {
			
           if(all[i] == randomNum) {
				
               isFound = true;
					
               break;
					
           
				}
        
			}
        if (!isFound)  {
			
            all[counter] = randomNum;
				
            counter++;
				
        
			}
    
		}

	}


}