public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] measurements = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (measurements [vertex] != 0) continue;
			
        int measure = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (measurements [i] != 0)  {
				
                measure += measurements [i];
					
                break;
					
            
				}
            measure ++;
				
        
			}
        maxHeight = Math.max (maxHeight, measure);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (measurements [i] != 0) break;
				
            measurements [i] = measure --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}