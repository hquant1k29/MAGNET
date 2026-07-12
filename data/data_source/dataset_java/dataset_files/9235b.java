public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        TreeSet<Integer> treeSet = new TreeSet<Integer>();
		
        int jumped = 0;
		
        for (int i = 0;
		 i < len;
		 i++)  {
		
            int x = A[i];
			
            if (x <= X)  {
			
                if (!treeSet.contains(x))  {
				
                    treeSet.add(x);
					
                    jumped += 1;
					
                    if (jumped == X)  {
					
                        return i;
						
                    
					}
                
				}
            
			}
        
		}
        return - 1;
		

	}


}