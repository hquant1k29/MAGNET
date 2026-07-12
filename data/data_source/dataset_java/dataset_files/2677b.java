public class GPTCloneBench  {

 int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] depths = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (depths [vertex] != 0) continue;
			
        int depth = 0;
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (depths [i] != 0)  {
				
                depth += depths [i];
					
                break;
					
            
				}
            depth ++;
				
        
			}
        maxHeight = Math.max (maxHeight, depth);
			
        for (int i = vertex;
			
        i != - 1;
			 i = parent [i])  {
			
            if (depths [i] != 0) break;
				
            depths [i] = depth --;
				
        
			}
    
		}
    return maxHeight;
		

	}


}