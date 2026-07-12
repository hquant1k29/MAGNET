public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] heights = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (heights [vertex] != 0) continue;
			
        int high = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (heights [i] != 0)  {
				
                high += heights [i];
					
                break;
					
            
				}
            high ++;
				
        
			}
        maxHeight = Math.max (maxHeight, high);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (heights [i] != 0) break;
				
            heights [i] = high --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}