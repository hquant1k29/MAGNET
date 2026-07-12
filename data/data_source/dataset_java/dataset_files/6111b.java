public class GPTCloneBench  {

int computeHeight ()  {
	
    int maxHeight = 0;
		
    int [] heights = new int [parent.length];
		
    for (int vertex = 0;
		
    vertex < n;
		 vertex ++)  {
		
        if (heights [vertex] != 0)  {
			
            continue;
				
        
			}
        
        int height = 0;
			
        int temp = vertex;
			
        while (temp != - 1)  {
			
            if (heights [temp] != 0)  {
				
                height += heights [temp];
					
                break;
					
            
				}
            
            height ++;
				
            temp = parent [temp];
				
        
			}
        
        maxHeight = Math.max (maxHeight, height);
			
        while (temp != - 1)  {
			
            if (heights [temp] != 0)  {
				
                break;
					
            
				}
            
            heights [temp] = height --;
				
            temp = parent [temp];
				
        
			}
    
		}
    return maxHeight;
		

	}


}