public class GPTCloneBench  {

  int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] lengths = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (lengths [vertex] != 0) continue;
			
        int length = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (lengths [i] != 0)  {
				
                length += lengths [i];
					
                break;
					
            
				}
            length ++;
				
        
			}
        maxHeight = Math.max (maxHeight, length);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (lengths [i] != 0) break;
				
            lengths [i] = length --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}