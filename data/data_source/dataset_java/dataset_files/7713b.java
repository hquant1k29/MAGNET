public class GPTCloneBench  {

 int solution (int X, int [] A)  {
	
    int size = A.length;
		
    Set<Integer> set = new HashSet<>();
		
    int cmp = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        int temp = A[x];
			
        if (temp <= X && !set.contains(temp))  {
			
            set.add(temp);
				
            cmp ++;
				
            if (cmp == X)  {
				
                time = x;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}