public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] sizes = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (sizes [vertex] != 0) continue;
			
        int size = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (sizes [i] != 0)  {
				
                size += sizes [i];
					
                break;
					
            
				}
            size ++;
				
        
			}
        maxHeight = Math.max (maxHeight, size);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (sizes [i] != 0) break;
				
            sizes [i] = size --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}