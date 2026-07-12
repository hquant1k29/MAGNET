public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    int[] tracker = new int[X];
		
    int traversed = 0;
		
    int time = -1;
		    for (int i = 0;
		 i < size;
		 i++)  {
		
        int temp = A[i];
			
        if (temp <= X && tracker[temp - 1] == 0)  {
			
            tracker[temp - 1]++;
				
            traversed++;
				
            if (traversed == X)  {
				
                time = i;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}