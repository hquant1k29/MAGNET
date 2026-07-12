public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] lengths = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (lengths [vertex] != 0) continue;
			
        int tall = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (lengths [i] != 0)  {
				
                tall += lengths [i];
					
                break;
					
            
				}
            tall ++;
				
        
			}
        maxHeight = Math.max (maxHeight, tall);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (lengths [i] != 0) break;
				
            lengths [i] = tall --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}