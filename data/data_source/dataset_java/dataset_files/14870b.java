public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int total = X * (X+1) / 2;
		
    int sum = 0;
		
    int time = 0;
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        sum += (A[i]-1);
			
        if(sum == total)  {
			
            time = i;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}