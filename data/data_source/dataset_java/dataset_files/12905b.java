public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int mark[] = new int[X];
		
    int count = 0;
		
    int time = -1;
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        if(mark[A[i]-1] == 0)  {
			
            mark[A[i]-1] = 1;
				
            count++;
				
        
			}
        if(count == X)  {
			
            time = i;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}