public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] extents = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (extents [vertex] != 0) continue;
			
        int distance = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (extents [i] != 0)  {
				
                distance += extents [i];
					
                break;
					
            
				}
            distance ++;
				
        
			}
        maxHeight = Math.max (maxHeight, distance);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (extents [i] != 0) break;
				
            extents [i] = distance --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}